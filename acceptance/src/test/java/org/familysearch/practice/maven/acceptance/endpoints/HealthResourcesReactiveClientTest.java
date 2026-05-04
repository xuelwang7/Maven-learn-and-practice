/*
 * © 2026 by Intellectual Reserve, Inc. All rights reserved.
 */

package org.familysearch.practice.maven.acceptance.endpoints;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.reactive.server.WebTestClient;

import org.familysearch.stack.java.test.autoconfigure.acceptance.AcceptanceTest;

/**
 * Acceptance tests for health endpoints
 */
@AcceptanceTest(sessionEnabled = false)
class HealthResourcesReactiveClientTest {

  @Autowired
  WebTestClient webTestClient;

  @Test
  void httpGetHealthCheckHeartbeat() {
    webTestClient.get()
                 .uri("/healthcheck/heartbeat")
                 .exchange()
                 .expectStatus().isOk();
  }

  @Test
  void httpGetHealthCheckVitals() {
    webTestClient.get()
                 .uri("/healthcheck/vitals")
                 .exchange()
                 .expectStatus().isOk();
  }

}
