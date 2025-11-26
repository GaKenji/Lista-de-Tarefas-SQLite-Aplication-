package recyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.listworks.R;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    private List<Tarefa> lista;

    public TaskAdapter(List<Tarefa> lista){
        this.lista = lista;
    }


    //Configura o click longo na RecyclerView
    public interface ClickLongo{ void onLongClick(Tarefa tarefa, int position);}
    private ClickLongo listener;
    public void setOnTaskLongClickListener(ClickLongo listener) {this.listener = listener;}


    //Configura o click curto na recyclerView
    public interface ClickCurto{ void onClick(Tarefa tarefa, int position);}
    private ClickCurto clickListener;
    public void setOnTaskClickListener(ClickCurto clickListener){this.clickListener = clickListener;}

    //Configurações do Adapter em si
    @NonNull
    @Override
    public TaskAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemLista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.tasks_item, parent, false);
        return new ViewHolder(itemLista);
    }
    @Override
    public void onBindViewHolder(@NonNull TaskAdapter.ViewHolder holder, int position) {
        Tarefa tarefa = lista.get(position);
        holder.textTarefa.setText(tarefa.getTarefa());

        //Implementa o click longo no item do recyclerView
        holder.itemView.setOnLongClickListener(v -> {
            if(listener != null){
                listener.onLongClick(tarefa, position);
            }
            return true;
        });

        //Implementando o click curto
        holder.itemView.setOnClickListener(v -> {
            if(clickListener != null){
                clickListener.onClick(tarefa, position);
            }
        });
    }
    @Override
    public int getItemCount() {
        return lista.size();
    }//retorna o tamanho da lista

    //Classe estática para o ViewHolder (Precisamos dela para indicar o que terá em cada item da RecyclerView)
    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView textTarefa;
        public ViewHolder(@NonNull View itemView){
            super(itemView);
            textTarefa = itemView.findViewById(R.id.textTarefa);
        }
    }
}
