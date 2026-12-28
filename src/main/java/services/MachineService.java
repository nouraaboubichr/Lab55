package services;

import entities.Machine;
import java.util.Date;
import java.util.List;
import javax.persistence.TemporalType;

public class MachineService extends AbstractService<Machine> {
    public MachineService() { super(Machine.class); }
    public List<Machine> findBetweenDate(Date d1, Date d2) {
        return queryDates("findBetweenDate", d1, d2);
    }
    public List<Machine> findBetweenDateNative(Date d1, Date d2) {
        return queryDates("findBetweenDateNative", d1, d2);
    }
    private List<Machine> queryDates(String name, Date d1, Date d2) {
        return transaction(s -> s.createNamedQuery(name, Machine.class)
                .setParameter("d1", d1, TemporalType.DATE)
                .setParameter("d2", d2, TemporalType.DATE)
                .list());
    }
}
