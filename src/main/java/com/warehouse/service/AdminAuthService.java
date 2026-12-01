package com.warehouse.service;

import com.warehouse.models.Admin;

public interface AdminAuthService {

	public Admin login(String username, String password);
}
