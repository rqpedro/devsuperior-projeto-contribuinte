import entities.TaxPayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner in = new Scanner(System.in);

        TaxPayer txp;
        List<TaxPayer> lista = new ArrayList<>();

        System.out.printf("Quantos contribuintes vocês vai diigitar? : ");
        int qtdContribuinte = in.nextInt();

        for (int i = 0; i < qtdContribuinte; i++) {
            System.out.println("\nDigite dos dados do " + (i + 1) + "° contribuinte: ");

            System.out.print("Renda anual com salário: ");
            double salaryIncome = in.nextDouble();

            System.out.print("Renda anual com prestação de serviços: ");
            double servicesIncome = in.nextDouble();

            System.out.print("Renda anual com ganho de capital: ");
            double capitalIncome = in.nextDouble();

            System.out.print("Gastos médicos: ");
            double healthSpending = in.nextDouble();

            System.out.print("Gastos educacionais: ");
            double educationSpending = in.nextDouble();

            lista.add(new TaxPayer(salaryIncome, servicesIncome, capitalIncome, healthSpending, educationSpending));

        }

        for (int i = 0; i < qtdContribuinte; i++) {
            System.out.println("\nResumo do " + (i + 1) + "° contribuinte:");
            System.out.printf(lista.get(i).toString());
        }
    }
}