package br.com.cinelist.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
 
import br.com.cinelist.model.Filme;
 
// >>> JpaRepository oferece os metodos prontos, o Filme representa o modelo e Log pro objeto de ipo long <<<
public interface FilmeRepository extends JpaRepository<Filme, Long> {
}
