/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package TestClasses;

import com.mycompany.quickchat_part2.Message;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class MessagePart3Test {

    public MessagePart3Test() {
    }

    @BeforeEach
    public void setUp() {

        Message.resetTotalMessages();

        // Test Data Message 1
        Message m1 = new Message(
                1,
                "+27834557896",
                "Did you get the cake?"
        );
        m1.sentMessage(1);

        // Test Data Message 2
        Message m2 = new Message(
                2,
                "+27838884567",
                "Where are you? You are late! I have asked you to be on time."
        );
        m2.sentMessage(3);

        // Test Data Message 3
        Message m3 = new Message(
                3,
                "+27834484567",
                "Yohoooo, I am at your gate."
        );
        m3.sentMessage(2);

        // Test Data Message 4
        Message m4 = new Message(
                4,
                "0838884567",
                "It is dinner time!"
        );
        m4.sentMessage(1);

        // Test Data Message 5
        Message m5 = new Message(
                5,
                "+27838884567",
                "Ok, I am leaving without you."
        );
        m5.sentMessage(3);
    }

    /**
     * Sent Messages array correctly populated
     */
    @Test
    public void testSentMessagesArray() {

        assertEquals(
                2,
                Message.getSentMessages().size()
        );
    }

    @Test
    public void testGetLongestMessage() {

        assertEquals(
                "Where are you? You are late! I have asked you to be on time.",
                Message.getLongestMessage()
        );
    }

    @Test
    public void testSearchByRecipient() {

        String result =
                Message.searchByRecipient(
                        "+27838884567"
                );

        assertTrue(
                result.contains(
                        "Where are you? You are late! I have asked you to be on time."
                )
        );

        assertTrue(
                result.contains(
                        "Ok, I am leaving without you."
                )
        );
    }

    @Test
    public void testSearchByMessageID() {

        Message msg =
                Message.getStoredMessages().get(0);

        String result =
                Message.searchByMessageID(
                        msg.getMessageID()
                );

        assertTrue(
                result.contains(
                        msg.getRecipient()
                )
        );

        assertTrue(
                result.contains(
                        msg.getMessage()
                )
        );
    }

    @Test
    public void testDeleteByHash() {

        Message msg =
                Message.getStoredMessages().get(0);

        String hash =
                msg.createMessageHash();

        String result =
                Message.deleteByHash(hash);

        assertTrue(
                result.contains(
                        "successfully deleted"
                )
        );
    }

    @Test
    public void testDisplayReport() {

        String report =
                Message.displayReport();

        assertTrue(
                report.contains(
                        "Did you get the cake?"
                )
        );

        assertTrue(
                report.contains(
                        "It is dinner time!"
                )
        );
    }

    @Test
    public void testStoredMessagesArray() {

        assertEquals(
                2,
                Message.getStoredMessages().size()
        );
    }

    @Test
    public void testDisregardedMessagesArray() {

        assertEquals(
                1,
                Message.getDisregardedMessages().size()
        );
    }

    @Test
    public void testMessageIDsArray() {

        assertEquals(
                5,
                Message.getMessageIDs().size()
        );
    }

    @Test
    public void testMessageHashesArray() {

        assertEquals(
                5,
                Message.getMessageHashes().size()
        );
    }
}