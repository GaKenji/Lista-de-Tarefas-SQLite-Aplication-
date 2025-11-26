package com.example.listworks.Activitys;

import android.content.ContentValues;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.listworks.R;
import com.google.android.material.textfield.TextInputEditText;

import BancoDeDados.TaskDAO;

public class TasksEditor extends AppCompatActivity implements View.OnClickListener {

    private ImageView imgSalvar;
    private TaskDAO taskDAO;
    private TextInputEditText editTarefa;
    private int idTarefa = -1;//-1 representa uma nova tarefa
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tasks_editor);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        taskDAO = new TaskDAO(this);//instancia uma variável para a manipulação do BD

        //pega os IDs dos componentes
        editTarefa = findViewById(R.id.edtNome);
        imgSalvar = findViewById(R.id.imagerViewSalvar);

        //pega as informações da intent quando o usuário entrar no modo edição de tarefas
        idTarefa = getIntent().getIntExtra("id", -1);
        String tarefaTxt = getIntent().getStringExtra("tarefa");
        if(idTarefa != -1){
            editTarefa.setText(tarefaTxt);
        }

        imgSalvar.setOnClickListener(this);//Seta o clique na ImagerView
    }

    @Override
    public void onClick(View v) {
        //seta as ações do clique na imagerView
        if(v.getId() == R.id.imagerViewSalvar){
            String tarefa = editTarefa.getText().toString().trim();
            if(tarefa.isEmpty()){
                Toast.makeText(this, "Digite alguma Tarefa", Toast.LENGTH_SHORT).show();
                return;
            }
            if(idTarefa == -1){
                inserirTarefa(tarefa);
            }else{
                editarTarefa(idTarefa, tarefa);
            }
        }
    }

    private void inserirTarefa(String tarefa){
        //insere uma nova tarefa(Registro) no BD
        ContentValues contValues = new ContentValues();
        contValues.put("tarefa", tarefa);

        long resul = taskDAO.inserir(contValues);
        if (resul > 0){
            Toast.makeText(this, "Tarefa Salva com sucesso!", Toast.LENGTH_SHORT).show();
            finish();
        }
        else{
            Toast.makeText(this, "Erro ao salvar a tarefa!", Toast.LENGTH_SHORT).show();
        }
    }

    private void editarTarefa(int idTarefa, String tarefa){
        //Altera um item selecionado no BD
        taskDAO.alteraRegistro(idTarefa, tarefa);
        Toast.makeText(this, "Tarefa Atualizada!", Toast.LENGTH_SHORT).show();
        finish();
    }
}