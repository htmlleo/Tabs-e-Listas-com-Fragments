package com.example.androidapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MemberDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_detail);

        TextView detailMemberName = findViewById(R.id.detail_member_name);
        TextView detailMemberRole = findViewById(R.id.detail_member_role);
        TextView detailMemberDescription = findViewById(R.id.detail_member_description);

        Member member = (Member) getIntent().getSerializableExtra("member");

        if (member != null) {
            detailMemberName.setText(member.getName());
            detailMemberRole.setText(member.getRole());
            detailMemberDescription.setText(member.getDescription());
        }
    }
}
