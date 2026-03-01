import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContactTest {

    private Contact makeValid() {
        return new Contact("C1", "Amy", "Ng", "3035551212", "8965 E Florida Ave");
    }

    @Test
    @DisplayName("Valid contact builds successfully")
    void validContactBuilds() {
        Contact c = makeValid();
        assertEquals("C1", c.getContactId());
        assertEquals("Amy", c.getFirst_Name());
        assertEquals("Ng", c.getLast_Name());
        assertEquals("3035551212", c.getPhone_num());
        assertTrue(c.getAddress().length() <= 30);
    }

    @Nested
    @DisplayName("Constructor validation")
    class ConstructorValidation {

        @Test
        void idNullThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Contact(null, "Amy", "Ng", "3035551212", "Addr"));
        }

        @Test
        void idTooLongThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Contact("12345678901", "Amy", "Ng", "3035551212", "Addr"));
        }

        @Test
        void firstNameTooLongThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Contact("C2", "ABCDEFGHIJK", "Ng", "3035551212", "Addr"));
        }

        @Test
        void phoneMustBe10Digits() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Contact("C3", "Amy", "Ng", "123", "Addr"));

            assertThrows(IllegalArgumentException.class,
                    () -> new Contact("C4", "Amy", "Ng", "30355ABCDE1", "Addr"));
        }

        @Test
        void addressTooLongThrows() {
            String tooLong = "1234567890123456789012345678901";
            assertThrows(IllegalArgumentException.class,
                    () -> new Contact("C5", "Amy", "Ng", "3035551212", tooLong));
        }
    }

    @Nested
    @DisplayName("Update validation")
    class UpdateValidation {

        @Test
        void updatesWorkAndValidate() {
            Contact c = makeValid();

            c.setFirst_Name("Zoe");
            assertEquals("Zoe", c.getFirst_Name());

            c.setLast_Name("Kim");
            assertEquals("Kim", c.getLast_Name());

            c.setPhone_num("7205550000");
            assertEquals("7205550000", c.getPhone_num());

            c.setAddress("1234 New Address Ln");
            assertEquals("1234 New Address Ln", c.getAddress());

            assertThrows(IllegalArgumentException.class, () -> c.setPhone_num("999"));
            assertThrows(IllegalArgumentException.class,
                    () -> c.setAddress("1234567890123456789012345678901"));
        }
    }
}

            c.setFirst_Name("Zoe");
            assertEquals("Zoe", c.getFirst_Name());

            c.setLast_Name("Kim");
            assertEquals("Kim", c.getLast_Name());

            c.setPhone_num("7205550000");
            assertEquals("7205550000", c.getPhone_num());

            c.setAddress("1234 New Address Ln");
            assertEquals("1234 New Address Ln", c.getAddress());

            int statusBeforeBad = c.getStatus();

            c.setPhone_num("999");
            assertEquals("7205550000", c.getPhone_num());
            assertTrue(c.getStatus() > statusBeforeBad);

            int statusBeforeBad2 = c.getStatus();

            c.setAddress("1234567890123456789012345678901"); // 31
            assertEquals("1234 New Address Ln", c.getAddress());
            assertTrue(c.getStatus() > statusBeforeBad2);
        }
    }

    @Nested
    @DisplayName("Contact + ContactService connection (service increments, store only accepts valid)")
    class ServiceConnection {

        @Test
        void serviceAddsValidButRejectsInvalidByStatus() {
            ContactService service = new ContactService();

            Contact good = makeValid();
            int serviceBefore = service.getStatus();
            service.add(good);
            assertEquals(serviceBefore, service.getStatus());
            assertNotNull(service.get("C1"));

            Contact bad = new Contact(null, "Amy", "Ng", "3035551212", "Addr");
            int serviceBeforeBad = service.getStatus();
            service.add(bad);

            assertTrue(service.getStatus() > serviceBeforeBad);
            assertNull(service.get(null)); // service.get(null) returns null by design
        }
        @Test
        void serviceUpdateRunsSetterValidationAndCanIncrementContactStatus() {
            ContactService service = new ContactService();
            service.createAndAdd("C9", "Amy", "Ng", "3035551212", "8965 E Florida Ave");

            Contact stored = service.get("C9");
            assertNotNull(stored);
            int contactBefore = stored.getStatus();
            int serviceBefore = service.getStatus();

            service.updatePhone_num("C9", "123");
            Contact storedAfter = service.get("C9");
            assertNotNull(storedAfter);
            assertEquals("3035551212", storedAfter.getPhone_num());
            assertTrue(storedAfter.getStatus() > contactBefore);
            assertEquals(serviceBefore, service.getStatus());
        }
    }
}
