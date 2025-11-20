import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.salesreportapi.model.SalesReport;

@Repository
public interface SalesReportRepository extends JpaRepository<SalesReport, Long> {
}