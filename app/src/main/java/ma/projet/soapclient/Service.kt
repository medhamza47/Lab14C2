package ma.projet.soapclient
import org.ksoap2.SoapEnvelope
import org.ksoap2.serialization.SoapObject
import org.ksoap2.serialization.SoapSerializationEnvelope
import org.ksoap2.transport.HttpTransportSE
class Service(private val url:String="http://10.0.2.2:8082/services/ws") {
 private val namespace="http://ws.soapAcount/"
 private fun call(method:String,properties:Map<String,Any> = emptyMap()):Any? {
  val request=SoapObject(namespace,method)
  properties.forEach { (k,v)->request.addProperty(k,v) }
  val env=SoapSerializationEnvelope(SoapEnvelope.VER11)
  env.setOutputSoapObject(request)
  HttpTransportSE(url,10000).call("",env)
  return env.response
 }
 fun getComptes():List<Compte> {
  val result=call("getComptes") as? SoapObject ?: return emptyList()
  fun parse(o:SoapObject):Compte? {
   val type=runCatching { TypeCompte.valueOf(o.getPropertySafelyAsString("type")) }.getOrNull() ?: return null
   return Compte(o.getPropertySafelyAsString("id").toLongOrNull(),o.getPropertySafelyAsString("solde").toDoubleOrNull()?:0.0,o.getPropertySafelyAsString("dateCreation"),type)
  }
  if(result.hasProperty("id")) return listOfNotNull(parse(result))
  return (0 until result.propertyCount).mapNotNull { i->(result.getProperty(i) as? SoapObject)?.let { parse(it) } }
 }
 fun createCompte(solde:Double,type:TypeCompte) { call("createCompte",mapOf("solde" to solde,"type" to type.name)) }
 fun deleteCompte(id:Long) { call("deleteCompte",mapOf("id" to id)) }
}

