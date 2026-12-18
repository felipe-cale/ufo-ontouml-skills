import {readFileSync, writeFileSync} from 'node:fs';
import {createHash} from 'node:crypto';
const argv=process.argv.slice(2),args={};
for(let i=0;i<argv.length;i+=2){
  if(!['--input','--output','--endpoint'].includes(argv[i])||!argv[i+1])
    throw Error('Usage: --input model.json --output report.json --endpoint http(s)://server/v1/verify');
  args[argv[i].slice(2)]=argv[i+1];
}
if(!args.input||!args.output||!args.endpoint)throw Error('Input, output and explicit endpoint required.');
const endpoint=new URL(args.endpoint);
if(!['http:','https:'].includes(endpoint.protocol))throw Error('Endpoint must be HTTP(S).');
const raw=readFileSync(args.input);
const project=JSON.parse(raw.toString('utf8').replace(/^\uFEFF/,''));
if(project.type!=='Project')throw Error('Expected an OntoUML Project.');
const report={endpoint:endpoint.href,checkedAt:new Date().toISOString(),
  modelSha256:createHash('sha256').update(raw).digest('hex'),status:'not-executed',
  limitation:'Structural verification only; does not prove all UFO premises or execute object examples.'};
try{
  const response=await fetch(endpoint,{method:'POST',headers:{'Content-Type':'application/json'},
    body:JSON.stringify({options:null,project}),signal:AbortSignal.timeout(45000)});
  report.httpStatus=response.status;
  const body=await response.text();
  try{report.response=JSON.parse(body);}catch{report.responseText=body;}
  if(!response.ok)throw Error(`HTTP ${response.status}`);
  if(!Array.isArray(report.response?.result))throw Error('Unexpected response: result must be an array.');
  report.findings=report.response.result;
  report.status=report.findings.length===0?'no-structural-findings':'findings';
  if(report.findings.length)process.exitCode=1;
}catch(error){report.status='error';report.error=String(error);process.exitCode=2;}
finally{
  writeFileSync(args.output,JSON.stringify(report,null,2)+'\n');
  console.log(JSON.stringify({status:report.status,findings:report.findings?.length,report:args.output}));
}
