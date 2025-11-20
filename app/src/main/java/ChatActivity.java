import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.zybooks.veteranservices.Message;
import com.zybooks.veteranservices.R;
import com.zybooks.veteranservices.viewmodel.MessageAdapter;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private EditText editTextMessage;
    private Button buttonSend;
    private MessageAdapter adapter;
    private List<Message> messagesList;

    private DatabaseReference databaseReference;
    private String currentUserId;
    private String receiverId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // Initialize views
        recyclerView = findViewById(R.id.recyclerViewMessages);
        editTextMessage = findViewById(R.id.editTextMessage);
        buttonSend = findViewById(R.id.buttonSend);

        // Get user IDs (from intent or Firebase Auth)
        currentUserId = "user1"; // Replace with actual user ID
        receiverId = getIntent().getStringExtra("receiverId");

        // Setup RecyclerView
        messagesList = new ArrayList<>();
        adapter = new MessageAdapter(messagesList, currentUserId);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Initialize Firebase
        databaseReference = FirebaseDatabase.getInstance().getReference("messages");

        // Load messages
        loadMessages();

        // Send message
        buttonSend.setOnClickListener(v -> sendMessage());
    }

    private void sendMessage() {
        String messageText = editTextMessage.getText().toString().trim();
        if (!messageText.isEmpty()) {
            String messageId = databaseReference.push().getKey();
            Message message = new Message(currentUserId, receiverId,
                    messageText, System.currentTimeMillis());

            databaseReference.child(messageId).setValue(message);
            editTextMessage.setText("");
        }
    }

    private void loadMessages() {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                messagesList.clear();
                for (DataSnapshot messageSnapshot : snapshot.getChildren()) {
                    Message message = messageSnapshot.getValue(Message.class);
                    // Filter messages for this conversation
                    if ((message.getSenderId().equals(currentUserId) &&
                            message.getReceiverId().equals(receiverId)) ||
                            (message.getSenderId().equals(receiverId) &&
                                    message.getReceiverId().equals(currentUserId))) {
                        messagesList.add(message);
                    }
                }
                adapter.notifyDataSetChanged();
                recyclerView.scrollToPosition(messagesList.size() - 1);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(ChatActivity.this,
                        "Failed to load messages", Toast.LENGTH_SHORT).show();
            }
        });
    }
}