import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.ObjectRepository

def response = WS.sendRequest(ObjectRepository.findTestObject('Object Repository/API_post_Test'))

WS.verifyResponseStatusCode(response, 200)

println("POST API Test PASSED!")