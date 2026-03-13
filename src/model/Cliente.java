package model;

    public class Cliente {
    private String Name;
    private String Sobrenome;

        public Cliente(String name, String sobrenome) {
            Name = name;
            Sobrenome = sobrenome;
        }

        public void Hello (){
        System.out.println("olá mundo!");
    }
    public void bye(){
        System.out.println("bay bay baby!");
    }

        public String getNameInteiro() {
            return Name + " " + Sobrenome;
        }

        public void setName(String name) {
            Name = name;
        }

        public String getSobrenome() {
            return Sobrenome;
        }

        public void setSobrenome(String sobrenome) {
            Sobrenome = sobrenome;

        }
    }




