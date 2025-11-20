package com.zybooks.veteranservices;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.zybooks.veteranservices.viewmodel.MessageAdapter;

import java.util.ArrayList;
import java.util.List;

public class HelpFragment extends Fragment {

    private RecyclerView recyclerView;
    private EditText editTextMessage;
    private Button buttonSend;
    private MessageAdapter adapter;
    private List<Message> messagesList;

    private DatabaseReference databaseReference;
    private String currentUserId = "veteran_user"; // Replace with actual user ID
    private String supportId = "support_admin"; // ID of support/admin person

    public HelpFragment() {
        // Required empty public constructor
    }

    public static HelpFragment newInstance() {
        return new HelpFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_help, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize views
        recyclerView = view.findViewById(R.id.recyclerViewMessages);
        editTextMessage = view.findViewById(R.id.editTextMessage);
        buttonSend = view.findViewById(R.id.buttonSend);

        // Setup RecyclerView
        messagesList = new ArrayList<>();
        adapter = new MessageAdapter(messagesList, currentUserId);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);

        // Initialize Firebase
        databaseReference = FirebaseDatabase.getInstance()
                .getReference("help_messages");

        // Load messages
        loadMessages();

        // Send message on button click
        buttonSend.setOnClickListener(v -> sendMessage());
    }

    private void sendMessage() {
        String messageText = editTextMessage.getText().toString().trim();

        if (messageText.isEmpty()) {
            Toast.makeText(getContext(), "Please enter a message",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Create message object
        String messageId = databaseReference.push().getKey();
        Message message = new Message(
                currentUserId,
                supportId,
                messageText,
                System.currentTimeMillis()
        );

        // Send to Firebase
        if (messageId != null) {
            databaseReference.child(messageId).setValue(message)
                    .addOnSuccessListener(aVoid -> {
                        editTextMessage.setText("");
                        // Scroll to bottom
                        if (messagesList.size() > 0) {
                            recyclerView.smoothScrollToPosition(messagesList.size() - 1);
                        }
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(getContext(), "Failed to send message",
                                    Toast.LENGTH_SHORT).show()
                    );
        }
    }

    private void loadMessages() {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                messagesList.clear();

                for (DataSnapshot messageSnapshot : snapshot.getChildren()) {
                    Message message = messageSnapshot.getValue(Message.class);

                    if (message != null) {
                        // Filter messages for this user's conversation with support
                        if ((message.getSenderId().equals(currentUserId) &&
                                message.getReceiverId().equals(supportId)) ||
                                (message.getSenderId().equals(supportId) &&
                                        message.getReceiverId().equals(currentUserId))) {
                            messagesList.add(message);
                        }
                    }
                }

                // Sort by timestamp
                messagesList.sort((m1, m2) ->
                        Long.compare(m1.getTimestamp(), m2.getTimestamp()));

                adapter.notifyDataSetChanged();

                // Scroll to bottom
                if (messagesList.size() > 0) {
                    recyclerView.scrollToPosition(messagesList.size() - 1);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), "Failed to load messages",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Clean up if needed
    }
}