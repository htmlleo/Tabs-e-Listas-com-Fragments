package com.example.androidapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MemberListFragment extends Fragment implements MemberAdapter.OnMemberClickListener {

    private RecyclerView memberRecyclerView;
    private MemberAdapter memberAdapter;
    private List<Member> memberList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_member_list, container, false);

        memberRecyclerView = view.findViewById(R.id.member_recycler_view);
        memberRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        memberList = new ArrayList<>();
        // Adicionar membros da equipe
        memberList.add(new Member("Leonardo Estevão Alves", "R.A: 00250458-1", "Estudante de desenvolvimento Android."));
        memberList.add(new Member("Vinicius Correia De Andrade", "R.A: 251953-1", "Estudante de desenvolvimento Android."));

        memberAdapter = new MemberAdapter(memberList, this);
        memberRecyclerView.setAdapter(memberAdapter);

        return view;
    }

    @Override
    public void onMemberClick(Member member) {
        Intent intent = new Intent(getActivity(), MemberDetailActivity.class);
        intent.putExtra("member", member);
        startActivity(intent);
    }
}
