package Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@EqualsAndHashCode(of="id")
@Entity (name="Entrada")
@Table(name="entradas")


public class Entrada {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long customer_id;
    private int tenure;
    private String contract_type;
    private String subscription_type;
    private double usage_time;
    private boolean login_frequency;
    private double payment_record;
    private double total_spend;
    private boolean churn;

    public Entrada (DatosRegistroEntrada datos){
        this.customer_id=null;
        this.tenure=datos.tenure();
        this.contract_type = datos.contract_type();
        this.subscription_type = datos.subscription_type();
        this.usage_time = datos.usage_time();
        this.login_frequency=datos.login_frequency();
        this.payment_record = datos.payment_record();
        this.total_spend = datos.total_spend();
        this.churn = datos.churn();

    }

    public void actualizarInformacion(DatosActualizacionEntrada datos){
        if(datos.contract_type()!=null){
            this.contract_type = datos.contract_type();
        }

    }
}
