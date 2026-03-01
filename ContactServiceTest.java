import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContactServiceTest {

    @Test
    void addAndGetWorks() {
        ContactService svc = new ContactService();
        svc.createAndAdd("A1", "John", "Doe", "1112223333", "10 Test St");

        Contact c = svc.get("A1");
        assertNotNull(c);
        assertEquals("John", c.getFirst_Name());
    }

    @Test
    void addingDuplicateIdThrows() {
        ContactService svc = new ContactService();
        svc.add(new Contact("A2", "John", "Doe", "1112223333", "10 Test St"));

        assertThrows(IllegalArgumentException.class, () ->
                svc.add(new Contact("A2", "Jane", "Doe", "4445556666", "11 Test St")));
    }

    @Test
    void deleteRemovesContact() {
        ContactService svc = new ContactService();
        svc.createAndAdd("A3", "Sam", "Hill", "9998887777", "20 Test St");

        svc.delete("A3");
        assertNull(svc.get("A3"));
    }

    @Test
    void deleteMissingThrows() {
        ContactService svc = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> svc.delete("NOPE"));
    }
    @Test
    void updatesChangeOnlyTargetField() {
        ContactService svc = new ContactService();
        svc.createAndAdd("A4", "Alex", "Stone", "3031112222", "30 Test St");

        svc.updateFirst_Name("A4", "Alec");
        assertEquals("Alec", svc.get("A4").getFirst_Name());
        assertEquals("Stone", svc.get("A4").getLast_Name());

        svc.updatePhone_num("A4", "3039990000");
        assertEquals("3039990000", svc.get("A4").getPhone_num());
    }
    @Test
    void updateMissingIdThrows() {
        ContactService svc = new ContactService();
        assertThrows(IllegalArgumentException.class,
                () -> svc.updateAddress("ZZZ", "Somewhere"));
    }
    @Test
    void updateInvalidValuesThrows() {
        ContactService svc = new ContactService();
        svc.createAndAdd("A5", "Tina", "Park", "7201234567", "40 Test St");

        assertThrows(IllegalArgumentException.class,
                () -> svc.updateFirst_Name("A5", "TOO_LONG_NAME"));
        assertThrows(IllegalArgumentException.class,
                () -> svc.updatePhone_num("A5", "123"));
    }
    @Test
    void snapshotIsReadOnly() {
        ContactService svc = new ContactService();
        svc.createAndAdd("A6", "Rae", "Lo", "9705551212", "50 Test St");

        assertEquals(1, svc.snapshot().size());
        assertThrows(UnsupportedOperationException.class,
                () -> svc.snapshot().clear());
    }
}
