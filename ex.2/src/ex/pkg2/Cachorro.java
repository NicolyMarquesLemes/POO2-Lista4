
package ex.pkg2;

class Cachorro extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Cachorro: Au Au!");
    }

    @Override
    public void mover() {
        System.out.println("Cachorro está correndo.");
    }
}
