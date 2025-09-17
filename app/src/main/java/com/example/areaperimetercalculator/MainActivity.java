package com.example.areaperimetercalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    //square
    EditText et_j_length;
    EditText et_j_width;
    ConstraintLayout cl_j_squareRectangleView;
    Spinner sp_j_shapes;
    TextView tv_j_areaPerimeter;
    ArrayAdapter<String> spinnerAdapter;


    //circle
    EditText et_j_radius;
    TextView tv_j_computedAreaPerimeterCircle;
    ConstraintLayout cl_j_circleView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainview), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //square
        et_j_length = findViewById(R.id.et_v_length);
        et_j_width = findViewById(R.id.et_v_width);
        cl_j_squareRectangleView = findViewById(R.id.cl_v_squareRectangle);
        sp_j_shapes = findViewById(R.id.sp_v_shapes);
        tv_j_areaPerimeter = findViewById(R.id.tv_v_computedValues);

        //cirlce
        et_j_radius = findViewById(R.id.et_v_radius);
        tv_j_computedAreaPerimeterCircle = findViewById(R.id.tv_v_computedAreaPerimeterCircle);
        cl_j_circleView = findViewById(R.id.cl_v_circle);


        //because we are making a simple drop down menu (spinner) that will only contain
        //strings as options. we can use a string array with the built-in array adapter
        //to populate spinner

        //we will use this to populate our spinner
        String[] shapes = new String[]{"Square","Rectangle","Circle","Triangle"};

        //adapter is what links the java code with the xml for the spinner

        spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,shapes);

        sp_j_shapes.setAdapter(spinnerAdapter);

        setupSpinnerChangeListener();
        textChangeListenerSquareRect();
        textChangeListenerRadius();

    }

    public void setupSpinnerChangeListener()
    {
        sp_j_shapes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
            {
                //0-3 indexes
                if(position == 0)
                {
                    //square
                    cl_j_squareRectangleView.setVisibility(View.VISIBLE);
                    hideConstraintView(cl_j_circleView);
                }
                else if(position == 1)
                {
                    //rectangle
                    cl_j_squareRectangleView.setVisibility(View.VISIBLE);
                    hideConstraintView(cl_j_circleView);
                }
                else if(position == 2)
                {
                    //circle
                    cl_j_circleView.setVisibility(View.VISIBLE);
                    hideConstraintView(cl_j_squareRectangleView);

                }
                else if(position == 3)
                {
                    //triangle

                    hideConstraintView(cl_j_circleView);
                    hideConstraintView(cl_j_squareRectangleView);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent)
            {

            }
        });
    }

    public void hideConstraintView(ConstraintLayout cl)
    {
        cl.setVisibility(View.INVISIBLE);
    }

    public void textChangeListenerSquareRect()
    {
        et_j_width.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s)
            {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                setAreaAndPerimeterSquareRect(et_j_length.getText().toString(), et_j_width.getText().toString());
            }
        });

        et_j_length.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            setAreaAndPerimeterSquareRect(et_j_length.getText().toString(), et_j_width.getText().toString());


            }
        });
    }

    public void textChangeListenerRadius()
    {
        et_j_radius.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            setAreaPerimeterCircle(et_j_radius.getText().toString());
            }
        });
    }
    public void setAreaAndPerimeterSquareRect(String lengthS, String widthS)
    {
        if(lengthS.isEmpty() || widthS.isEmpty())
        {
            return;
        }
        double length = Double.parseDouble(lengthS);
        double width = Double.parseDouble(widthS);

        double area = length*width;
        double perimeter = length + length + width + width;

        tv_j_areaPerimeter.setText("Area = " + area + "\nPerimeter = " + perimeter);

    }

    public void setAreaPerimeterCircle(String radiusS)
    {
        if(radiusS.isEmpty())
        {
            return;
        }
        double radius = Double.parseDouble(radiusS);
        double pi = Math.PI;

        double area = pi * Math.pow(radius, 2);

        double perimeter = 2 * pi * radius;

        tv_j_computedAreaPerimeterCircle.setText("Area = " + area + "\nPerimeter = " + perimeter);
    }



}