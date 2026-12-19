package ma.projet.soapclient
import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class CompteAdapter(private val onDelete:(Compte)->Unit):RecyclerView.Adapter<CompteAdapter.Holder>() {
 private var items:List<Compte> = emptyList()
 fun update(values:List<Compte>){items=values;notifyDataSetChanged()}
 class Holder(val label:TextView):RecyclerView.ViewHolder(label)
 override fun onCreateViewHolder(parent:ViewGroup,viewType:Int)=Holder(TextView(parent.context).apply {
  setPadding(24,24,24,24);textSize=18f
 })
 override fun getItemCount()=items.size
 override fun onBindViewHolder(holder:Holder,position:Int){
  val c=items[position]
  holder.label.text="${c.id} — ${c.type} — ${c.solde} — ${c.dateCreation}"
  holder.label.setOnLongClickListener { onDelete(c);true }
 }
}

