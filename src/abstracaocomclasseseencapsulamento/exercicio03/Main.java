package abstracaocomclasseseencapsulamento.exercicio03;
import java.util.Scanner;

/* Enunciado: Escreva um código onde temos o controle de banho de um petshop, a maquina de banhos dos pets deve ter as
seguintes operações:
- Dar banho no pet;
- Abastecer com água;
- Abastecer com shampoo;
- verificar nivel de água;
- verificar nivel de shampoo;
- verificar se tem pet no banho;
- colocar pet na maquina;
- retirar pet da máquina;
- limpar maquina.

Siga as seguintes regras para implementação:
- A maquina de banho deve permitir somente 1 pet por vez;
- Cada banho realizado irá consumir 10 litros de água e 2 litros de shampoo;
- A máquina tem capacidade máxima de 30 litros de água e 10 litros de shampoo;
- Se o pet for retirado da maquina sem estar limpo será necessário limpar a máquina para permitir a entrada de outro
pet;
- A limpeza da máquina ira consumir 3 litros de água e 1 litro de shampoo;
- O abastecimento de água e shampoo deve permitir 2 litros por vez que for acionado; */

public class Main {

    private final static Scanner scanner = new Scanner(System.in);
    private final static BathingMachine bathingMachine = new BathingMachine();

    public static void main(String[] args) {
        scanner.useDelimiter("\\n");
        var option = -1;

        do {
            System.out.println("===Escolha uma das opções===");
            System.out.println("1 - Dar banho no pet");
            System.out.println("2 - Abastecer a máquina com água");
            System.out.println("3 - Abastecer a máquina com shampoo");
            System.out.println("4 - Verificar água da máquina");
            System.out.println("5 - Verificar shampoo da máquina");
            System.out.println("6 - Verificar se tem pet na máquina");
            System.out.println("7 - Colocar pet na máquina");
            System.out.println("8 - Retirar pet da máquina");
            System.out.println("9 - Limpar a máquina");
            System.out.println("0 - Sair");
            option = scanner.nextInt();

            switch (option) {
                case 1 -> bathingMachine.takeAShower();
                case 2 -> setWater();
                case 3 -> setShampoo();
                case 4 -> verifyWater();
                case 5 -> verifyShampoo();
                case 6 -> checkIfHasPetInMachine();
                case 7 -> setPetInPetMachine();
                case 8 -> bathingMachine.removePet();
                case 9 -> bathingMachine.washMachine();
                case 0 -> System.exit(0);
                default -> System.out.println("Opção inválida");
            }
        }while (true);
    }

    private static void setWater() {
        System.out.println("Colocando água na máquina");
        bathingMachine.addWater();
    }

    private static void setShampoo() {
        System.out.println("Colocando shampoo na máquina");
        bathingMachine.addShampoo();
    }

    private static void verifyWater() {
        var amount = bathingMachine.getWater();
        System.out.println("A quantidade de água disponível é: " + amount + " litro(s)");
    }

    private static void verifyShampoo() {
        var amount = bathingMachine.getShampoo();
        System.out.println("A quantidade de shampoo disponível é: " + amount + " litro(s)");
    }

    private static void checkIfHasPetInMachine() {
        var hasPet = bathingMachine.hasPet();
        System.out.println(hasPet ? "Tem pet na máquina" : "Não tem pet na máquina");
    }

    public static void setPetInPetMachine(){

        if (bathingMachine.hasPet()) {
            System.out.println("Não é possível colocar mais de um pet na máquina");
            return;
        }
        var name = "";
        while (name == null || name.isEmpty()){
            System.out.println("Informe o nome do pet:");
            name = scanner.next();
        }

        var pet = new Pet(name);
        if (bathingMachine.setPet(pet)) {
            System.out.println("O pet " + pet.getName() + " foi colocado na máquina");
        } else {
            System.out.println("Não foi possível colocar o pet na máquina");
        }

    }



}
