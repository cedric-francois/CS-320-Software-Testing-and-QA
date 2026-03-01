public class Contact {

    private static final int MAXIM_ID_LENGTH = 10;
    private static final int MAXIM_NAME_LENGTH = 10;
    private static final int PHONE_LENGTH = 10;
    private static final int MAXIM_ADDRESS_LENGTH = 30;

    private final String contactId;
    private String first_Name;
    private String last_Name;
    private String phone_num;
    private String address;

    public Contact(String contactId, String first_Name, String last_Name, String phone_num, String address) {

        if (contactId == null) {
            throw new IllegalArgumentException("contactId cannot be null");
        } else if (contactId.trim().isEmpty()) {
            throw new IllegalArgumentException("contactId cannot be blank");
        } else if (contactId.length() > MAXIM_ID_LENGTH) {
            throw new IllegalArgumentException("contactId must be 1-" + MAXIM_ID_LENGTH + " characters");
        }

        if (first_Name == null) {
            throw new IllegalArgumentException("first_Name cannot be null");
        } else if (first_Name.trim().isEmpty()) {
            throw new IllegalArgumentException("first_Name cannot be blank");
        } else if (first_Name.length() > MAXIM_NAME_LENGTH) {
            throw new IllegalArgumentException("first_Name must be 1-" + MAXIM_NAME_LENGTH + " characters");
        }

        if (last_Name == null) {
            throw new IllegalArgumentException("last_Name cannot be null");
        } else if (last_Name.trim().isEmpty()) {
            throw new IllegalArgumentException("last_Name cannot be blank");
        } else if (last_Name.length() > MAXIM_NAME_LENGTH) {
            throw new IllegalArgumentException("last_Name must be 1-" + MAXIM_NAME_LENGTH + " characters");
        }

        if (phone_num == null) {
            throw new IllegalArgumentException("phone_num cannot be null");
        } else if (phone_num.length() != PHONE_LENGTH) {
            throw new IllegalArgumentException("phone_num must be exactly " + PHONE_LENGTH + " digits");
        } else {
            int i = 0;
            while (i < phone_num.length()) {
                if (!Character.isDigit(phone_num.charAt(i))) {
                    throw new IllegalArgumentException("phone_num must contain only digits");
                }
                i++;
            }
        }

        if (address == null) {
            throw new IllegalArgumentException("address cannot be null");
        } else if (address.trim().isEmpty()) {
            throw new IllegalArgumentException("address cannot be blank");
        } else if (address.length() > MAXIM_ADDRESS_LENGTH) {
            throw new IllegalArgumentException("address must be 1-" + MAXIM_ADDRESS_LENGTH + " characters");
        }

        this.contactId = contactId;
        this.first_Name = first_Name;
        this.last_Name = last_Name;
        this.phone_num = phone_num;
        this.address = address;
    }

    public String getContactId() { return contactId; }
    public String getFirst_Name() { return first_Name; }
    public String getLast_Name() { return last_Name; }
    public String getPhone_num() { return phone_num; }
    public String getAddress() { return address; }

    public void setFirst_Name(String first_Name) {
        if (first_Name == null) {
            throw new IllegalArgumentException("first_Name cannot be null");
        } else if (first_Name.trim().isEmpty()) {
            throw new IllegalArgumentException("first_Name cannot be blank");
        } else if (first_Name.length() > MAXIM_NAME_LENGTH) {
            throw new IllegalArgumentException("first_Name must be 1-" + MAXIM_NAME_LENGTH + " characters");
        }
        this.first_Name = first_Name;
    }

    public void setLast_Name(String last_Name) {
        if (last_Name == null) {
            throw new IllegalArgumentException("last_Name cannot be null");
        } else if (last_Name.trim().isEmpty()) {
            throw new IllegalArgumentException("last_Name cannot be blank");
        } else if (last_Name.length() > MAXIM_NAME_LENGTH) {
            throw new IllegalArgumentException("last_Name must be 1-" + MAXIM_NAME_LENGTH + " characters");
        }
        this.last_Name = last_Name;
    }

    public void setPhone_num(String phone_num) {
        if (phone_num == null) {
            throw new IllegalArgumentException("phone_num cannot be null");
        } else if (phone_num.length() != PHONE_LENGTH) {
            throw new IllegalArgumentException("phone_num must be exactly " + PHONE_LENGTH + " digits");
        } else {
            int i = 0;
            while (i < phone_num.length()) {
                if (!Character.isDigit(phone_num.charAt(i))) {
                    throw new IllegalArgumentException("phone_num must contain only digits");
                }
                i++;
            }
        }
        this.phone_num = phone_num;
    }

    public void setAddress(String address) {
        if (address == null) {
            throw new IllegalArgumentException("address cannot be null");
        } else if (address.trim().isEmpty()) {
            throw new IllegalArgumentException("address cannot be blank");
        } else if (address.length() > MAXIM_ADDRESS_LENGTH) {
            throw new IllegalArgumentException("address must be 1-" + MAXIM_ADDRESS_LENGTH + " characters");
        }
        this.address = address;
    }
}
