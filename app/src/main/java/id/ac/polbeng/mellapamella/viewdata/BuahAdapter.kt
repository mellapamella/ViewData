package id.ac.polbeng.mellapamella.viewdata

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import id.ac.polbeng.mellapamella.viewdata.databinding.ListItemBinding

class BuahAdapter(
        private val dataBuah: Array<String>,
        private val dataGambar: Array<Int>
    ) : RecyclerView.Adapter<BuahAdapter.BuahHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BuahHolder {
            val binding = ListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return BuahHolder(binding)
        }

        //set data ke recylerview
        override fun onBindViewHolder(holder: BuahHolder, position: Int) {
            //manggil dan set data
            holder.binding.tvNamaBuah.text = dataBuah.get(position)
            holder.binding.imgBuah.setImageResource(dataGambar[position])
        }

        //tampilkan data
        override fun getItemCount(): Int = dataBuah.size

        //deklarasi id pada customAdapter, id yang ada pada list_item
        inner class BuahHolder(val binding: ListItemBinding):
            RecyclerView.ViewHolder(binding.root)
    }

