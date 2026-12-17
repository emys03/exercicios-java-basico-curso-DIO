package abstracaocomclasseseencapsulamento.exercicio03;

public class BathingMachine {

    private boolean clean = true;
    private int water = 30;
    private int shampoo = 10;
    private Pet pet;


    public void takeAShower() {
        if (this.pet == null) {
            System.out.println("Coloque o pet na máquina para iniciar o banho");
            return;
        }
        if (this.water < 10) {
            System.out.println("Quantidade de água disponível: " + this.water + "L");
            System.out.println("Quantidade de água insuficiente! Adicione até chegar a pelo menos 10L");
            return;
        }
        if (this.shampoo < 2) {
            System.out.println("Quantidade de shampoo disponível: " + this.shampoo + "L");
            System.out.println("Quantidade de shampoo insuficiente! Adicione até chegar a pelo menos 2L");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        System.out.println("O pet " + pet.getName() + " está limpo");
    }

    public void addWater() {
        if (water + 2 > 30) {
            System.out.println("Não é possível adicionar mais água para que a capacidade máxima não seja excedida");
            return;
        }

        water += 2;
    }

    public void addShampoo() {
        if (shampoo + 2 > 10) {
            System.out.println("Não é possível adicionar mais shampoo para que a capacidade máxima não seja excedida");
            return;
        }

        shampoo += 2;
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public boolean setPet(Pet pet) {
        if (!this.clean) {
            System.out.println("A máquina está suja! para colocar o pet é necessário limpá-la");
            return false;
        }

        if (hasPet()) {
            System.out.println("O pet " + this.pet.getName() + " está na máquina nesse momento");
            return false;
        }

        this.pet = pet;
        return true;
    }

    public void removePet() {
        if (!hasPet()) {
            System.out.println("Não há pet na máquina para retirar");
            return;
        }

        this.clean = this.pet.isClean();
        System.out.println("O pet " + this.pet.getName() + " foi retirado da máquina");
        this.pet = null;
    }

    public void washMachine() {
        if (this.water < 3) {
            System.out.println("A quantidade de água é insuficiente!");
            return;
        }
        if (this.shampoo < 1) {
            System.out.println("A quantidade de shampoo é insuficiente!");
            return;
        }
        this.water -= 3;
        this.shampoo -= 1;
        this.clean = true;
        System.out.println("A máquina foi limpa");
    }
}

