package com.smartdormitory.infra;

import com.smartdormitory.domain.Announcement;
import com.smartdormitory.domain.AnnouncementRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryAnnouncementRepository
        implements AnnouncementRepository {

    private final List<Announcement> announcements = new ArrayList<>();

    @Override
    public void save(Announcement announcement) {
        announcements.add(announcement);
    }

    @Override
    public List<Announcement> findAll() {
        return new ArrayList<>(announcements);
    }

    @Override
    public void deleteByIndex(int index) {
        if (index < 0 || index >= announcements.size()) {
            throw new IllegalArgumentException("Хабарландыру табылмады!");
        }

        announcements.remove(index);
    }
}