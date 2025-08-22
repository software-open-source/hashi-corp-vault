package org.software.open.source.hashi.corp.vault;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class VaultController {

	private final VaultConfiguration vaultConfiguration;

	@GetMapping("/getDataFromVault")
	public void getDataFromVault() {
		log.info("DBUser :: {}", vaultConfiguration.getDbuser());
		log.info("UserName :: {}", vaultConfiguration.getUsername());
		log.info("Password :: {}", vaultConfiguration.getPassword());

	}
}
