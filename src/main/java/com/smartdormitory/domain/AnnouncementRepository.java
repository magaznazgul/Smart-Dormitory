package com.smartdormitory.domain;

import java.util.List;

public interface AnnouncementRepository {

    void save(Announcement announcement);

    List<Announcement> findAll();

    void deleteByIndex(int index);
}