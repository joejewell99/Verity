export interface Scenario {id:string;name:string;securityProperty:string;intendedBehaviour:string;initialConditions:string;inputExplanation:string;databaseExplanation:string;ordinaryInput:string}
export interface Example {scenario?:Scenario;authorship:string;remediation:string;id:string;name:string;description:string;filename:string;sourceCode:string;sourceHash:string;verificationSupported:boolean}
export interface Location {file:string;startLine:number;endLine:number;startColumn:number;endColumn:number;message:string}
export interface Finding extends Location {id:string;ruleId:string;title:string;description:string;severity:string;dataFlowSteps:Location[]}
export interface Analysis {verificationScenarios?:Record<string,string>;runId:string;status:string;sourceHash:string;findings:Finding[];duration:number;errorMessage?:string;persistenceStatus:string}
export interface Row {id:number;owner_id:number;title:string;body:string}
export interface Verification {runId:string;status:string;sourceHash:string;outcome:string;expectedBehaviour:string;observedBehaviour?:string;ordinaryRecords?:Row[];expectedRecords?:Row[];observedRecords?:Row[];unexpectedRecords?:Row[];testInput?:string;errorMessage?:string;persistenceStatus:string}
