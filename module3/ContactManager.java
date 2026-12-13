import java.util.*; 
 
public class ContactManager { 
 
    public static void main(String[] args) { 
 
        HashMap<String, Contact> contacts = new HashMap<>(); 
 
        // Step 4: add contacts here 
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Arjok Guguai", new Contact("Aj Gugu", "+1 123 515 7729"));
        contacts.put("Peyour Guguai", new Contact("P ai", "+1 123 678 5543"));
        contacts.put("Ayak Guguai", new Contact("Yak gu", "+1 123 456 7789"));
        contacts.put("Victoria Bilkui", new Contact("Vic B", "+1 123 456 7890"));
 
        // Step 5: look up a contact 

        Contact found = contacts.get("Ada Lovelace");

        if(found == null){
            System.out.println("Contact not found");
        } else{
            System.out.println(found);
        }

        Contact unknown = contacts.get("Whooo?");

        if(unknown==null){
            System.out.println("Contact not found.");
        } else{
            System.out.println("unknown");
        }
 
        // Step 6: print sorted list 
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());  
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));  
        System.out.println("\n=== All Contacts ===");

        for(Contact contact: sorted){
            System.out.println(contact);
        }
    } 
}