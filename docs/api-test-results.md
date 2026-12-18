PS D:\ai-business-ops-platform> function Test-Api($method, $url, $body) {
>>   try {
>>     $r = Invoke-WebRequest -Method $method -Uri $url -ContentType "application/json" -Body $body -UseBasicParsing
>>     Write-Host "$($r.StatusCode) $($r.Content)"
>>   } catch {                                              
>>     $resp = $_.Exception.Response                        
>>     $reader = New-Object System.IO.StreamReader($resp.GetResponseStream())                                           
>>     Write-Host "$([int]$resp.StatusCode) $($reader.ReadToEnd())"                                                     
>>   }                                                      
>> }                                                        
>> $b = "http://localhost:8080/api/requests"
PS D:\ai-business-ops-platform> Test-Api GET $b
200 [{"id":101,"title":"Laptop request","category":"IT support","priority":"High","status":"Open","requester":"Asha Rao"}]                                                          
PS D:\ai-business-ops-platform> Test-Api GET "$b/101"       
200 {"id":101,"title":"Laptop request","category":"IT support","priority":"High","status":"Open","requester":"Asha Rao"}
PS D:\ai-business-ops-platform> Test-Api GET "$b/99999"
404 
PS D:\ai-business-ops-platform> Test-Api POST $b '{"title":"Desk repair","category":"Facilities","priority":"Low","requester":"Ravi Shah"}'
201 {"id":102,"title":"Desk repair","category":"Facilities","priority":"Low","status":"Open","requester":"Ravi Shah"}   
PS D:\ai-business-ops-platform> Test-Api POST $b '{"title":"  ","category":"Facilities","priority":"Low"}'              
400                                                         
PS D:\ai-business-ops-platform> Test-Api POST $b '{"title":"Fix door","category":"Facilities","priority":"Urgent"}'
400 
PS D:\ai-business-ops-platform> Test-Api PUT "$b/101" '{"title":"Laptop replacement","category":"IT support","priority":"High","status":"In progress","requester":"Asha Rao"}'      
200 {"id":101,"title":"Laptop replacement","category":"IT support","priority":"High","status":"In progress","requester":"Asha Rao"}
PS D:\ai-business-ops-platform> Test-Api PUT "$b/99999" '{"title":"x","category":"y","priority":"Low"}'
404 
PS D:\ai-business-ops-platform> Test-Api DELETE "$b/101"
200 Deleted
PS D:\ai-business-ops-platform> Test-Api GET "$b/101"
404 

# Class 8: API test results

| # | Test | Expected | Actual |
|---|---|---|---|
| 1 | GET list | 200, array | 200 |
| 2 | GET existing ID | 200 | 200 |
| 3 | GET unknown ID | 404 | 404 |
| 4 | POST valid | 201, status Open | 201, id 102 |
| 5 | POST blank title | 400 | 400 |
| 6 | POST invalid priority | 400 | 400 |
| 7 | PUT existing ID | 200, updated | 200 |
| 8 | PUT unknown ID | 404 | 404 |
| 9 | DELETE existing ID | 200 | 200 Deleted |
| 10 | GET after delete | 404 | 404 |

Tested with PowerShell (Invoke-WebRequest) against http://localhost:8080.