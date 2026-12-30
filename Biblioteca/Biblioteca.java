import java.util.ArrayList;

public class Biblioteca{

    public static int contarDisponiveis(ArrayList<Livros> livros){
        int disp=0;
        for(int i=0;i<livros.size();i++){
            if(livros.get(i).isDisponivel()){
                disp++;
            }
        }     
        return disp;
    }

    public static int buscar(ArrayList<Livros> livros, String titulo){
        for(int i=0;i<livros.size();i++){
            if(livros.get(i).getTitulo().equalsIgnoreCase(titulo)){
                return i;
            }
        }
        return -1;
    }


    public static boolean emprestarPorTitulo(ArrayList<Livros> livros, String titulo) {
        int pos=buscar(livros, titulo);
        if (pos==-1) {
            return false;                      // livro não existe
        }
        return livros.get(pos).emprestar();    // true ou false, conforme o livro
    }

    public static boolean devolverPorTitulo(ArrayList<Livros> livros, String titulo) {
        int pos=buscar(livros,titulo);
        if(pos==-1){
            return false;
        }
        return livros.get(pos).devolver();
    }

public static void main(String[] args) {
    ArrayList<Livros> livros = new ArrayList<>();
    livros.add(new Livros("Dom Casmurro"));
    livros.add(new Livros("Iracema"));
    livros.add(new Livros("Senhora"));

    System.out.println(emprestarPorTitulo(livros, "iracema"));   // true
    System.out.println(devolverPorTitulo(livros, "iracema"));    // true
    System.out.println(devolverPorTitulo(livros, "iracema"));    // false
    System.out.println(devolverPorTitulo(livros, "Quincas"));    // false
    System.out.println(contarDisponiveis(livros));               // 3                

    for (Livros l : livros) {
        System.out.println(l);
    }
}

    
}

class Livros{
    private String titulo;
    private boolean disponivel;

    public Livros(String titulo){
        this.titulo=titulo;
        this.disponivel=true;
    }

    public String getTitulo(){
        return titulo;
    }

    public boolean isDisponivel(){
        return disponivel;
    }

    public boolean emprestar(){
        if(disponivel){
            this.disponivel=false;
            return true;
        }
        return false;
    }

    public boolean devolver(){
        if(!disponivel){
            this.disponivel=true;
            return true;
        }
        return false;
    }

    @Override
    public String toString(){
        String disponibilidade;
        if(disponivel){
            disponibilidade="disponivel";
        } else{
            disponibilidade="emprestado";
        }
        return titulo+" - "+disponibilidade;
    }






}