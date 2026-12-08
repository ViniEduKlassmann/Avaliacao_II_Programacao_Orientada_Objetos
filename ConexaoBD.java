import java.sql.Connection;
import java.sql.DriverManager;
import java.io.FileInputStream;
import java.util.Properties;

/* Instrução de como conectar o banco de dados ao sistema.

1. verificar na pagina Config.properties esta com a mesma porta no Xampp no mysql

2- Primeiramente é necessario rodar o scrpt do banco de dados batalhaderobos
no Workbench, para criar criar o banco de dados e suas tabelas para que o projeto
para que o projeto possa adicionar os dados dentro do Bando.

3. Executar a classe ConexaoBD.java para testar a conexão.

4. Depois que confirmar que a conexão está correta pode executar a classe main 
.*/

public class ConexaoBD {
    private static Connection conn;
    public static Connection getConnection() throws Exception{
        try{
            if(conn == null || conn.isClosed()){

                Properties config = new Properties();

                FileInputStream arquivo = new FileInputStream("config.properties");

                config.load(arquivo);
                arquivo.close();

                conn = DriverManager.getConnection(
                    config.getProperty("url"),
                    config.getProperty("usuario"),
                    config.getProperty("senha")
                );
            }

            return conn;

        }catch(Exception e){
            throw new Exception("Conexão Falhou: " + e.getMessage());
        }
    }

    public static void closeConnect(){
        try{
            if(conn!=null){
                conn.close();
            }
        }catch(Exception e){
            System.out.println("[LOG] Encerrar conexão apresentou falhas.");
        }
    }

    public static void main (String[] args){
        try{
            getConnection();
            System.out.println("Conexão realizada com sucesso!");
        
        closeConnect();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

