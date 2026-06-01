package com.maito.lab22jni;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    // Déclaration des méthodes natives (JNI)
    public native String helloFromJNI();
    public native int factorial(int n);
    public native String reverseString(String s);
    public native int sumArray(int[] values);
    public native double benchmarkNative(int iterations); // Extension

    // Chargement de la bibliothèque C++ générée par CMake
    static {
        System.loadLibrary("maito-native-lib");
    }

    private TextView tvHello, tvFact, tvReverse, tvArray, tvBenchmark;
    private Button btnRun;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvHello = findViewById(R.id.tvHello);
        tvFact = findViewById(R.id.tvFact);
        tvReverse = findViewById(R.id.tvReverse);
        tvArray = findViewById(R.id.tvArray);
        tvBenchmark = findViewById(R.id.tvBenchmark);
        btnRun = findViewById(R.id.btnRun);

        btnRun.setOnClickListener(v -> executeJniTests());
    }

    private void executeJniTests() {
        // 1. Hello World
        tvHello.setText(helloFromJNI());

        // 2. Factoriel
        int fact10 = factorial(10);
        if (fact10 >= 0) {
            tvFact.setText("Résultat : " + fact10);
        } else {
            tvFact.setText("Erreur native, code = " + fact10);
        }

        // 3. Reverse String
        String original = "JNI is powerful!";
        String reversed = reverseString(original);
        tvReverse.setText("Original : " + original + "\nInversé : " + reversed);

        // 4. Sum Array
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = sumArray(numbers);
        tvArray.setText("Somme native = " + sum);

        // 5. Benchmark Bonus
        runBenchmark();
    }

    private void runBenchmark() {
        int iterations = 10000000; // 10 millions

        tvBenchmark.setText("Calcul en cours...");

        // Benchmark Java
        long startJava = System.nanoTime();
        double resultJava = 0.0;
        for (int i = 1; i <= iterations; i++) {
            resultJava += (double) i / 3.14159;
        }
        long endJava = System.nanoTime();
        long durationJavaMs = (endJava - startJava) / 1000000;

        // Benchmark C++
        long startNative = System.nanoTime();
        double resultNative = benchmarkNative(iterations);
        long endNative = System.nanoTime();
        long durationNativeMs = (endNative - startNative) / 1000000;

        String report = String.format(
                "Temps d'exécution Java : %d ms\nTemps d'exécution C++ : %d ms\nLe C++ est ~%.1fx plus rapide !",
                durationJavaMs, durationNativeMs, (double) durationJavaMs / Math.max(1, durationNativeMs)
        );
        tvBenchmark.setText(report);
    }
}
