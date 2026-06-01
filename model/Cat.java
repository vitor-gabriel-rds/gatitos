package model;

import enums.FurColor;
import enums.Habitat;

public class Cat extends Animal {
    private int lives;
    private FurColor furColor;
    private boolean isIndoor;
    private String favoriteFood;
    private int purringFrequency;
    private boolean isNeutered;

    public Cat(String name, int speed, int age, double weight, Habitat habitat, FurColor furColor, boolean isIndoor, String favoriteFood, int purringFrequency, boolean isNeutered) {
        super(name, speed, age, weight, habitat, false);
        this.lives = 7;
        this.furColor = furColor;
        this.isIndoor = isIndoor;
        this.favoriteFood = favoriteFood;
        this.purringFrequency = purringFrequency;
        this.isNeutered = isNeutered;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " fala: Miau! (Frequência do ronrono: " + purringFrequency + " Hz)");
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " está dormindo por 14 horas no lugar mais quente disponível.");
    }

    public void move(int distance, int speed) {
        System.out.println(getName() + " saltou " + distance + " metros a uma velocidade de " + speed + " km/h.");
    }

    public void move(int distance, String target) {
        System.out.println(getName() + " se aproxima silenciosamente de " + target + " ao longo de uma distância de " + distance + " metros.");
    }

    public void purr() {
        System.out.println(getName() + " está ronronando suavemente a " + purringFrequency + " Hz.");
    }

    public void loseLife() {
        if (lives > 0) {
            lives--;
            if (lives == 0) {
                System.out.println(getName() + " não tem mais vidas restantes.");
            } else {
                System.out.println(getName() + " perdeu uma vida. Vidas restantes: " + lives);
            }
        } else {
            System.out.println(getName() + " não tem mais vidas restantes.");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Vidas: " + lives);
        System.out.println("Cor da Pelagem: " + furColor.getDisplayName());
        System.out.println("Gato de Interior: " + (isIndoor ? "Sim" : "Não"));
        System.out.println("Comida Favorita: " + favoriteFood);
        System.out.println("Frequência do Ronrono: " + purringFrequency + " Hz");
        System.out.println("Castrado: " + (isNeutered ? "Sim" : "Não"));
    }

    public int getLives() {
        return lives;
    }

    public FurColor getFurColor() {
        return furColor;
    }

    public boolean isIndoor() {
        return isIndoor;
    }

    public String getFavoriteFood() {
        return favoriteFood;
    }

    public int getPurringFrequency() {
        return purringFrequency;
    }

    public boolean isNeutered() {
        return isNeutered;
    }
}