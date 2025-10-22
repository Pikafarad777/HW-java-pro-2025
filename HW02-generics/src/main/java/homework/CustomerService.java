package homework;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

@SuppressWarnings({"java:S1186", "java:S1135", "java:S1172"}) // при выполнении ДЗ эту аннотацию надо удалить
public class CustomerService {
    private final TreeMap<CustomerKey, Map.Entry<Customer, String>> map =
            new TreeMap<>(Comparator.comparingLong(CustomerKey::getScores));

    // todo: 3. надо реализовать методы этого класса
    // важно подобрать подходящую Map-у, посмотрите на редко используемые методы, они тут полезны

    public Map.Entry<Customer, String> getSmallest() {
        if (map.isEmpty()) return null;

        Map.Entry<CustomerKey, Map.Entry<Customer, String>> entry = map.firstEntry();
        Customer original = entry.getValue().getKey();

        // создаём копию
        Customer copy = new Customer(original.getId(), original.getName(), original.getScores());

        return Map.entry(copy, entry.getValue().getValue());
    }

    public Map.Entry<Customer, String> getNext(Customer customer) {
        CustomerKey lookupKey = new CustomerKey(customer.getId(), customer.getScores());
        Map.Entry<CustomerKey, Map.Entry<Customer, String>> next = map.higherEntry(lookupKey);
        return next != null
                ? Map.entry(
                        new Customer(
                                next.getValue().getKey().getId(),
                                next.getValue().getKey().getName(),
                                next.getValue().getKey().getScores()),
                        next.getValue().getValue())
                : null;

        // это "заглушка, чтобы скомилировать"
    }

    public void add(Customer customer, String data) {
        CustomerKey key = new CustomerKey(customer.getId(), customer.getScores());
        map.put(key, Map.entry(customer, data));
    }
}
