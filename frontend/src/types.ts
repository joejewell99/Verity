export interface Example {authorship:string;remediation:string;id:string;name:string;filename:string;sourceCode:string;sourceHash:string}
export interface Location {file:string;startLine:number;endLine:number;startColumn:number;endColumn:number;message:string}
export interface Finding extends Location {id:string;ruleId:string;title:string;description:string;severity:string;dataFlowSteps:Location[];explanation?:string}
export interface Analysis {verificationScenarios?:Record<string,string>;runId:string;status:string;sourceHash:string;findings:Finding[];duration:number;errorMessage?:string;persistenceStatus:string}
