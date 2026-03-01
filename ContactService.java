import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private final Map<String, Contact> store = new HashMap<>();

    public void add(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("contact cannot be null");
        }

        String id = contact.getContactId();

        if (id == null) {
            throw new IllegalArgumentException("contactId cannot be null");
        } else if (id.trim().isEmpty()) {
            throw new IllegalArgumentException("contactId cannot be blank");
        } else if (store.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate contactId: " + id);
        }

        store.put(id, contact);
    }

    public Contact createAndAdd(String contactId, String first_Name, String last_Name, String phone_num, String address) {
        Contact c = new Contact(contactId, first_Name, last_Name, phone_num, address);
        add(c);
        return c;
    }

    public void delete(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("contactId cannot be null");
        } else if (contactId.trim().isEmpty()) {
            throw new IllegalArgumentException("contactId cannot be blank");
        }

        Contact removed = store.remove(contactId);
        if (removed == null) {
            throw new IllegalArgumentException("No contact found for id: " + contactId);
        }
    }

    public void updateFirst_Name(String contactId, String first_Name) {
        Contact c = requireExisting(contactId);
        c.setFirst_Name(first_Name);
    }

    public void updateLast_Name(String contactId, String last_Name) {
        Contact c = requireExisting(contactId);
        c.setLast_Name(last_Name);
    }

    public void updatePhone_num(String contactId, String phone_num) {
        Contact c = requireExisting(contactId);
        c.setPhone_num(phone_num);
    }

    public void updateAddress(String contactId, String address) {
        Contact c = requireExisting(contactId);
        c.setAddress(address);
    }

    public Contact get(String contactId) {
        return store.get(contactId);
    }

    public Map<String, Contact> snapshot() {
        return Collections.unmodifiableMap(store);
    }

    private Contact requireExisting(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("contactId cannot be null");
        } else if (contactId.trim().isEmpty()) {
            throw new IllegalArgumentException("contactId cannot be blank");
        }

        Contact c = store.get(contactId);
        if (c == null) {
            throw new IllegalArgumentException("No contact found for id: " + contactId);
        }
        return c;
    }
}
