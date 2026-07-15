package com.cyber.posb.core.data.database.mappers;

import com.cyber.posb.core.data.database.entity.ServersEntity;
import com.cyber.posb.core.domain.model.Servers;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ServersMapper {

    /** Convert Entity to Model */
    public static List<Servers> fromEntity(List<ServersEntity> list) {
        if (list == null) return Collections.emptyList();
        return list.stream()
                .map(ServersMapper::fromEntity)
                .collect(Collectors.toList());
    }

    public static Servers fromEntity(ServersEntity e) {
        if (e == null) return null;
        return map(
                e.getId(),
                e.getServer_name(),
                e.getServer_url()
        );
    }

    /** Convert Model to Entity */
    public static List<ServersEntity> toEntity(List<Servers> list) {
        if (list == null) return Collections.emptyList();
        return list.stream()
                .map(ServersMapper::toEntity)
                .collect(Collectors.toList());
    }

    public static ServersEntity toEntity(Servers m) {
        if (m == null) return null;
        ServersEntity e = new ServersEntity();
        e.setId(m.getId());
        e.setServer_name(m.getServer_name());
        e.setServer_url(m.getServer_url());
        return e;
    }

    /** Helper */
    private static Servers map(
            int id, String server_name, String server_url
    ) {
        Servers m = new Servers();
        m.setId(id);
        m.setServer_name(server_name);
        m.setServer_url(server_url);
        return m;
    }
}
