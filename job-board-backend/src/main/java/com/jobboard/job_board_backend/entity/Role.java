package com.jobboard.job_board_backend.entity;

import org.springframework.security.core.GrantedAuthority;

public enum Role implements GrantedAuthority {
    EMPLOYER,
    JOB_SEEKER;

    @Override
    public String getAuthority() {
        return name();
    }
}
