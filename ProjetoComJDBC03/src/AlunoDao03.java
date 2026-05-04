import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AlunoDao03 {
//inserir

	public void inserir(String nome, String cpf) {
		String sql = "INSERT INTO alunos (nome, cpf) VALUES (?,?)";
		try (Connection conn = Conexao.getConnection(); PreparedStatement ecsqlp = conn.prepareStatement(sql)) {
			ecsqlp.setString(1, nome);
			ecsqlp.setString(2, cpf);
			ecsqlp.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Falha na inserção");
		}
	}
	// UPDATE

	public void atualizar(String novoNome, String novoCpf, int novoId_aluno) {
		String sql = "UPDATE alunos SET nome = ?, cpf = ? WHERE id_alunos = ?";
		try (Connection conn = Conexao.getConnection(); PreparedStatement ecsqlp = conn.prepareStatement(sql)) {
			ecsqlp.setString(1, novoNome);
			ecsqlp.setString(2, novoCpf);
			ecsqlp.setInt(3, novoId_aluno);
			ecsqlp.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Falha na atulização do aluno!");
		}
	}
	// DELETE

	public void delete(int id_aluno) {
		String sql = "DELETE FROM alunos WHERE id_alunos = ?";
		try (Connection conn = Conexao.getConnection(); PreparedStatement ecsqlp = conn.prepareStatement(sql)) {
			ecsqlp.setInt(1, id_aluno);
			ecsqlp.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Falha ao deletar aluno! ");
		}
	}

	// SELECT * FROM
	public List<String> listar() {
		List<String> alunos = new ArrayList<>();
		String sql = "SELECT * FROM alunos";
		try (Connection conn = Conexao.getConnection();
				Statement ecsqls = conn.createStatement();
				ResultSet arCon = ecsqls.executeQuery(sql)) {
			while (arCon.next()) {
				alunos.add(arCon.getInt("id_alunos") + " - " + arCon.getString("nome") + " - " + arCon.getString("cpf"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Falha ao listar!");
		}
	return alunos;
	}
}
