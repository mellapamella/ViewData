package id.ac.polbeng.mellapamella.viewdata

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import id.ac.polbeng.mellapamella.viewdata.BuahAdapter
import id.ac.polbeng.mellapamella.viewdata.databinding.ActivityRecyclerBinding

class RecylerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecyclerBinding

    //deklarasi
    var dataBuah = arrayOf("Alpukat","Durian","Jambu Air","Manggis","Strawberry")

        var dataGambar= arrayOf(
            R.drawable.alpukat,
            R.drawable.durian,
            R.drawable.jambuair,
            R.drawable.manggis,
            R.drawable.strawberry)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecyclerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //custom adapter, nnt dibuatkan constructor nnti akan di buat contrut di custom adpater
        val adapter = BuahAdapter(dataBuah, dataGambar)
        //buat layout manaager
        val layoutManager = LinearLayoutManager(applicationContext)
        //manggil listnya
        binding.recylerView.adapter = adapter
        binding.recylerView.layoutManager = layoutManager
    }
}