package ma.projet.soapclient
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.*
import java.util.concurrent.Executors
class MainActivity:AppCompatActivity() {
 private val io=Executors.newSingleThreadExecutor()
 private val service=Service()
 private lateinit var adapter:CompteAdapter
 override fun onCreate(savedInstanceState:Bundle?){
  super.onCreate(savedInstanceState)
  val layout=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL }
  val amount=EditText(this).apply { hint="Solde";inputType=android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL }
  val type=Spinner(this).apply { adapter=ArrayAdapter(this@MainActivity,android.R.layout.simple_spinner_dropdown_item,TypeCompte.values()) }
  val create=Button(this).apply { text="Créer un compte" }
  val refresh=Button(this).apply { text="Actualiser" }
  val list=RecyclerView(this).apply { layoutManager=LinearLayoutManager(this@MainActivity) }
  adapter=CompteAdapter { c->c.id?.let { id->work { service.deleteCompte(id);service.getComptes() } } }
  list.adapter=adapter
  layout.addView(amount);layout.addView(type);layout.addView(create);layout.addView(refresh);layout.addView(list)
  setContentView(layout)
  create.setOnClickListener {
   val value=amount.text.toString().toDoubleOrNull()
   if(value==null){amount.error="Solde invalide";return@setOnClickListener}
   val selected=type.selectedItem as TypeCompte
   work { service.createCompte(value,selected);service.getComptes() }
  }
  refresh.setOnClickListener { work { service.getComptes() } }
  work { service.getComptes() }
 }
 private fun work(action:()->List<Compte>){
  io.execute {
   try { val values=action();runOnUiThread { adapter.update(values) } }
   catch(e:Exception){runOnUiThread { Toast.makeText(this,e.message?:"Erreur SOAP",Toast.LENGTH_LONG).show() }}
  }
 }
 override fun onDestroy(){io.shutdown();super.onDestroy()}
}

