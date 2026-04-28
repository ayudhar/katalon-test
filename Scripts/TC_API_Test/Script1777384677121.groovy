import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.ObjectRepository

def response = WS.sendRequest(ObjectRepository.findTestObject('Object Repository/API_Test'))

WS.verifyResponseStatusCode(response, 200)
WS.verifyElementPropertyValue(response, 'userId', 1)

println("API Test PASSED!")