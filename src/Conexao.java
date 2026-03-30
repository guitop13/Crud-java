
import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao{
    public static Connection conecta(){
        try{
               Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/empresa",
            "root",
            ""
        );
        System.out.println("conectado com sucesso");
        return conn;
        }
        catch (Exception e){ 
        e.printStackTrace();
        return null;
        }
    }
}


/*import java.sql.Connection;
import java.sql.PreparedStatement;

public class FuncionarioDAO {

    public void inserir(String nome, double salario) {

        String sql = "INSERT INTO funcionario (nome, salario) VALUES (?, ?)";

        try {
            Connection conn = Conexao.conectar();

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nome);
            ps.setDouble(2, salario);

            ps.executeUpdate();

            System.out.println("Funcionario inserido!");

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}/* */
    



