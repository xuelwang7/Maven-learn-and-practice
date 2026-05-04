/*
 * © 2026 by Intellectual Reserve, Inc. All rights reserved.
 */

package org.familysearch.practice.maven.acceptance.endpoints;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.reactive.function.BodyInserters;

import org.familysearch.stack.java.test.autoconfigure.acceptance.AcceptanceTest;

/**
 * Acceptance tests for SampleResource
 */
@AcceptanceTest(sessionEnabled = false)
class SampleResourcesReactiveClientTest {

  @Autowired
  WebTestClient webTestClient;

  @Test
  void sampleEndpointUsingPost() {
    webTestClient.post()
                 .uri("/sample")
                 .contentType(MediaType.TEXT_PLAIN)
                 .body(BodyInserters.fromValue("World"))
                 .exchange()
                 .expectStatus().is2xxSuccessful()
                 .expectBody().jsonPath("$.message").isEqualTo("Hello, World!");
  }

  @Test
  void sampleEndpointUsingGetAndQueryParam() {
    webTestClient.get()
                 .uri("/sample?name={name}", "Rodger")
                 .exchange()
                 .expectStatus().is2xxSuccessful()
                 .expectBody().jsonPath("$.message").isEqualTo("Hello, Rodger!");
  }

}
