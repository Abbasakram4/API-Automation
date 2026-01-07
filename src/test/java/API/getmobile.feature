Feature: Get request for the mobile phones

Scenario: Get all the mobile phones 

Given url "https://api.restful-api.dev/objects"
When method GET
Then status 200
And print response

Scenario: Fetching single user 
Given url "https://api.restful-api.dev/objects/1"
When method GET
Then status 200
And print response


Scenario: Creating the new mobile id 

Given url "https://api.restful-api.dev/objects"
And def postbody =
"""
{
   "name": "Apple note 6 ",
   "data": {
      "year": 2025,
      "price": 122121212,
      "CPU model": "Intel Core i911",
      "Hard disk size": "11 TB"
   }
}
"""
And request postbody
When method POST 
Then status 200
And print response
And def id = response.id
And print id
And def durl = "https://api.restful-api.dev/objects/"
And def furl = durl+id 
And print furl
Given url furl
When method DELETE 
Then status 200
And print response.message


Scenario: Updating the mobile data using id 

Given url "https://api.restful-api.dev/objects/ff8081819782e69e019afc1abc6e1bd3"
And def body = 
"""
{
   "name": "Galaxy Fold S7",
   "data": {
      "year": 2025,
      "price": 10000000,
      "CPU model": "Intel Core i10",
      "Hard disk size": "2 TB",
      "color": "Grey"
   }
}
"""
And request body
When method PUT 
Then status 200
And print response
And def id = response.id
And print id
And def year = response.data.year
And print year
And def exp = "Galaxy Fold S7"
And def name  = response.name
And match exp == name
Then print "Response and name are validated"
