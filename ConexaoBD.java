import java.sql.Connection;
import java.sql.DriverManager;
import java.io.FileInputStream;
import java.util.Properties;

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
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }finally{
            closeConnect();
        }
    }
}

