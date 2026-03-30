package com.example.soccerapp.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.soccerapp.R;
import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.model.Team;
import com.example.soccerapp.repository.TeamRepository;
import com.example.soccerapp.adapter.TeamAdapter;

import java.util.List;

public class TeamFragment extends Fragment {

    private TeamRepository repo = new TeamRepository();

    public TeamFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_team, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);

        DataProvider provider = new DataProvider();
        List<Team> teams = provider.createSampleTeams();

        for (Team t : teams) {
            repo.add(t);
        }

        TeamAdapter adapter = new TeamAdapter(repo.getAll());
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        return view;
    }
}