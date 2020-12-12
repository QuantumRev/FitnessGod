package com.example.fitnessgod;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fitnessgod.listElements.ExerciseElement;
import com.example.fitnessgod.listElements.FoodElement;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.Arrays;

public class Menu extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    private NavigationView nv;
    private Toolbar tb;
    private DrawerLayout dl;
    private Context context;
    private RecyclerView exerciseView;
    private RecyclerView mealView;
    private MyOpenHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        User user = connectDb();
        context=this;
        /***
         * Side menu
         */
        navigationDrawer();
        /***
         * Menu elements
         */
        if(user.getIndice()==1){
            routineType1();
            foodMenu1();
        }
        else if(user.getIndice()==2){
            routineType2();
            foodMenu2();
        }else{
            routineType3();
            foodMenu3();
        }
    }

    /***
     * Connects to the sql database, extracts the user data, creates an instance of User and returns it
     * @return Instance of User cerated with the data extracted from the database
     */
    private User connectDb(){
        db = new MyOpenHelper(this);
        SQLiteDatabase sqldb = db.getReadableDatabase();
        Cursor c = sqldb.rawQuery("SELECT * FROM users2", null);
        if(c.moveToFirst()){
            do{
                User user= new User(c.getInt(0), c.getString(1), c.getString(2), c.getInt(3), c.getInt(4),
                        c.getInt(5), c.getString(6), c.getInt(7));
                return user;
            }while(c.moveToNext());
        }else{
            Toast.makeText(this, "No existen registros en la base de datos", Toast.LENGTH_SHORT).show();
            return null;
        }
    }

    /***
     * Makes the drawerMenu close if its open instead of going back to the previous activity when the back button is pressed
     */
    @Override
    public void onBackPressed() {
        if(dl.isDrawerOpen(GravityCompat.START)){
            dl.closeDrawer(GravityCompat.START);
        }else{
            new AlertDialog.Builder(context)
                    .setTitle("Volver")
                    .setMessage("¿Quieres volver a la pantalla inicial?")
                    // Specifying a listener allows you to take an action before dismissing the dialog.
                    // The dialog is automatically dismissed when a dialog button is clicked.
                    .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            Intent i = new Intent(context,MainActivity.class);
                            startActivity(i);
                        }
                    })
                    // A null listener allows the button to dismiss the dialog and take no further action.
                    .setNegativeButton(android.R.string.no, null)
                    .show();
        }
    }
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem){
        Intent i;
        switch (menuItem.getItemId()){
            case R.id.profile:
                i = new Intent(this,UserData.class);
                startActivity(i);
                break;
            case R.id.settings:
                i = new Intent(this,SettingsActivity.class);
                startActivity(i);
                break;
        }
        return true;
    }


    /***
     * Load the navigationDrawer for the side menu and top toolbar
     */
    public void navigationDrawer(){
        dl = findViewById(R.id.drawer_layout);
        tb = findViewById(R.id.toolbar);
        nv = findViewById(R.id.nav_view);

        setSupportActionBar(tb);

        nv.bringToFront();
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this,dl,tb,R.string.open_nav_drawer,R.string.closed_nav_drawer);
        dl.addDrawerListener(toggle);

        toggle.syncState();
        nv.setNavigationItemSelectedListener(this);
    }

    /***
     * Loads the routines for type 1 users (Underweight)
     */
    public void routineType1(){
        /***
         * Horizontal RecyclerView for Exercices
         */
        ArrayList<Object> excList = new ArrayList<Object>();

        excList.add(new ExerciseElement("Flexiones estaticas","baje y mantenga la posición con el ángulo del codo a 90º durante 30 segundos, si resulta muy difícil coloque las rodillas en el suelo",10,5,R.drawable.routine1_underweight));
        excList.add(new ExerciseElement("Triceps con silla"," Con las piernas extendidas, vaya \"sentándose\" hasta formar un ángulo de 90 º con los codos y vuelva a subir, no debe tocar el piso. Repita el ejercicio durante 30 segundos.",10,5,R.drawable.routine2_underweight));
        excList.add(new ExerciseElement("Zancada Lateral","Para hacer este ejercicio manténgase de pie y después dé un paso hacia adelante hasta que el muslo quede paralelo al piso y la rodilla doblada en un ángulo de 90 º, después regrese a la posición inicial y cambie la pierna, alternando la pierna durante 30 segundos\n",10,10,R.drawable.routine3_underweight));
        excList.add(new ExerciseElement("Posición Superman","Para hacer este ejercicio, acuéstese en el piso boca abajo con las piernas y los brazos estirados, luego levante ligeramente las piernas y los brazos y vuelva a la posición inicial. Repita el ejercicio durante 30 segundos\n",10,10,R.drawable.routine4_underweight));

        RecyclerViewAdapter adapter = new RecyclerViewAdapter(excList,true,this);
        exerciseView=findViewById(R.id.excView);
        exerciseView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        exerciseView.setAdapter(adapter);
    }
    /***
     * Loads the food menu for type 1 users (Underweight)
     */
    public void foodMenu1(){
        /***
         * Horizontal RecyclerView for Foods
         */
        ArrayList<Object> foodList = new ArrayList<Object>();

        ArrayList<String> food1 = new ArrayList<>(Arrays.asList("Leche entera", "Jamón cocido", "Queso", "Aguacate", "Pan"));
        ArrayList<String> food2 = new ArrayList<>(Arrays.asList("Cafe", "Mandarina", "Pan", "Jamon"));
        ArrayList<String> food3 = new ArrayList<>(Arrays.asList("Lentejas", "Cebolla", "Pimiento rojo", "Zanahoria", "Patata", "Diente de ajo", "Chorizo", "Pimenton", "Sal", "Aceite"));
        ArrayList<String> food4 = new ArrayList<>(Arrays.asList("Pasta", "Bacon", "Nata de montar", "Huevo", "Queso rallado"));
        ArrayList<String> food5 = new ArrayList<>(Arrays.asList("Pan integral", "Cebolleta", "Tomate", "Soja", "Jamón cocido", "Aceite de oliva", "Huevo", "Hojas de lechuga", "Diente de ajo", "Sal"));
        ArrayList<String> food6 = new ArrayList<>(Arrays.asList("Pechuga de pollo", "Bacon", "Pimiento verde", "Cebolla", "Mozzarella", "Salsa de tomate", "Aceite", "Salsa barbacoa"));

        foodList.add(new FoodElement("Tostada de queso, jamón y aguacate y un vaso de leche",food1,520,R.drawable.breakfast1_underweight));
        foodList.add(new FoodElement("Bocadillo de jamón, mandarina y café",food2,400,R.drawable.breakfast2_underweight));
        foodList.add(new FoodElement("Lentejas con Chorizo",food3,430,R.drawable.lunch1_underweight));
        foodList.add(new FoodElement("Pasta Carbonara",food4,660,R.drawable.lunch2_underweight));
        foodList.add(new FoodElement("Sandwich vegetal con huevo",food5,420,R.drawable.dinner1_underweight));
        foodList.add(new FoodElement("Pizza Barbacoa",food6,600,R.drawable.dinner2_underweight));

        RecyclerViewAdapter adapter2 = new RecyclerViewAdapter(foodList,false,this);
        mealView=findViewById(R.id.excView2);
        mealView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mealView.setAdapter(adapter2);
    }

    /***
     * Loads the routines for type 2 users (Average)
     */
    public void routineType2(){
        /***
         * Horizontal RecyclerView for Exercices
         */
        ArrayList<Object> excList = new ArrayList<Object>();

        excList.add(new ExerciseElement("Running","Correr es un excelente ejercicio de resistencia con el que tonificas tu cuerpo y quemarás grasa. 20/30 minutos al dia",30,1,R.drawable.routine1_average));
        excList.add(new ExerciseElement("Salto con cuerda","Durante un minuto con descanso de 30 segundos. Repetir 5 veces",10,5,R.drawable.routine2_average));
        excList.add(new ExerciseElement("Sentadillas con salto","Durante 30 segundos con descanso de 30 segundos. Repetir 10 veces\n",15,10,R.drawable.routine3_average));
        excList.add(new ExerciseElement("Skipping","Elevar las rodillas hacia el pecho rápidamente durante 30 segundos con descanso de 30 segundos. Repetir 10 veces\n",15,10,R.drawable.routine4_average));

        RecyclerViewAdapter adapter = new RecyclerViewAdapter(excList,true,this);
        exerciseView=findViewById(R.id.excView);
        exerciseView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        exerciseView.setAdapter(adapter);
    }
    /***
     * Loads the food menu for type 2 users (Average)
     */
    public void foodMenu2(){
        /***
         * Horizontal RecyclerView for Foods
         */
        ArrayList<Object> foodList = new ArrayList<Object>();

        ArrayList<String> food1 = new ArrayList<>(Arrays.asList("Zumo", "Pan", "Paté"));
        ArrayList<String> food2 = new ArrayList<>(Arrays.asList("Leche", "Cereal"));
        ArrayList<String> food3 = new ArrayList<>(Arrays.asList("Muslos de pollo", "Patatas", "Cebolla", "Aceite de oliva", "Tomillo seco", "Sal", "Pimienta"));
        ArrayList<String> food4 = new ArrayList<>(Arrays.asList("Filete de salmon", "Judias verdes", "Zanahoria", "Tomate cherry", "Cebolla", "Calabacin", "Aceite", "Sal", "Pimienta"));
        ArrayList<String> food5 = new ArrayList<>(Arrays.asList("Boquerones", "Aceite de oliva", "Ralladura de limon", "Diente de ajo", "Perejil", "Sal", "Pimienta"));
        ArrayList<String> food6 = new ArrayList<>(Arrays.asList("Brócoli", "Cebolla", "Gambas", "Aceite de oliva", "Cucharada sopera de soja", "Diente de ajo"));

        foodList.add(new FoodElement("Tostada con Zumo de narajan",food1,300,R.drawable.breakfast1_average));
        foodList.add(new FoodElement("Cereal con Leche",food2,250,R.drawable.breakfast2_average));
        foodList.add(new FoodElement("Pollo con patatas al horno",food3,510,R.drawable.lunch1_average));
        foodList.add(new FoodElement("Salmón con salteado de verduras",food4,430,R.drawable.lunch2_average));
        foodList.add(new FoodElement("Boquerones al horno",food5,240,R.drawable.dinner1_average));
        foodList.add(new FoodElement("Brócoli salteado con gambas",food6,220,R.drawable.dinner2_average));

        RecyclerViewAdapter adapter2 = new RecyclerViewAdapter(foodList,false,this);
        mealView=findViewById(R.id.excView2);
        mealView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mealView.setAdapter(adapter2);
    }

    /***
     * Loads the routines for type 3 users (Overweight)
     */
    public void routineType3(){
        /***
         * Horizontal RecyclerView for Exercices
         */
        ArrayList<Object> excList = new ArrayList<Object>();

        excList.add(new ExerciseElement("Sentadillas","Separa ligeramente las piernas y haz el gesto de sentarte, manteniendo el peso en los talones.",15,10 ,R.drawable.routine1_overweight));
        excList.add(new ExerciseElement("Flexiones","Apoyamos las manos en el suelo y bajamos el cuerpo, manteniendo la espalda recta y echando los codos hacia atrás.",10,10,R.drawable.routine2_overweight));
        excList.add(new ExerciseElement("Abominales","Nos tumbamos en el suelo boca arriba, con las piernas flexionadas y una apertura similar al ancho de las caderas.",15,10,R.drawable.routine3_overweight));
        excList.add(new ExerciseElement("Jumping Jacks","Consiste en abrir y cerrar las piernas mientras se dan saltos, y se puede incluir también el abrir y cerrar los brazos.",15,30,R.drawable.routine4_overweight));

        RecyclerViewAdapter adapter = new RecyclerViewAdapter(excList,true,this);
        exerciseView=findViewById(R.id.excView);
        exerciseView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        exerciseView.setAdapter(adapter);
    }

    /***
     * Loads the food menu for type 3 users (Overweight)
     */
    public void foodMenu3(){
        /***
         * Horizontal RecyclerView for Foods
         */
        ArrayList<Object> foodList = new ArrayList<Object>();

        ArrayList<String> food1 = new ArrayList<>(Arrays.asList("Pan tostado", "Tomate", "Kiwi", "Sal"));
        ArrayList<String> food2 = new ArrayList<>(Arrays.asList("Yogur natural", "Manzana", "Canela"));
        ArrayList<String> food3 = new ArrayList<>(Arrays.asList("Berenjena", "Pollo", "Tomate frito", "Cebolla", "Zanahoria", "Aceite de oliva", "Sal", "Pimienta"));
        ArrayList<String> food4 = new ArrayList<>(Arrays.asList("Lubina", "Patata", "Cebolla", "Agua", "Aceite de oliva", "Sal"));
        ArrayList<String> food5 = new ArrayList<>(Arrays.asList("Puerro", "Patata", "Caldo de verdura", "Queso", "Aceite de oliva", "Sal", "Pimienta"));
        ArrayList<String> food6 = new ArrayList<>(Arrays.asList("Pollo", "Cebolla", "Cilantro", "Agua", "Champiñones", "Caldo", "Aceite de oliva", "Crema de leche", "Sal", "Pimienta"));

        foodList.add(new FoodElement("Tostada integral con tomate y kiwi",food1,200,R.drawable.breakfast1_average));
        foodList.add(new FoodElement("Yogur con manzana",food2,120,R.drawable.breakfast2_average));
        foodList.add(new FoodElement("Berenjena rellena",food3,260,R.drawable.lunch1_average));
        foodList.add(new FoodElement("Lubina al horno",food4,230,R.drawable.lunch2_average));
        foodList.add(new FoodElement("Caldo de puerro",food5,150,R.drawable.dinner1_average));
        foodList.add(new FoodElement("Pollo con champiñones",food6,240,R.drawable.dinner2_average));

        RecyclerViewAdapter adapter2 = new RecyclerViewAdapter(foodList,false,this);
        mealView=findViewById(R.id.excView2);
        mealView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mealView.setAdapter(adapter2);
    }

    public Context getContext() {
        return context;
    }

    public void setContext(Context context) {
        this.context = context;
    }
}
