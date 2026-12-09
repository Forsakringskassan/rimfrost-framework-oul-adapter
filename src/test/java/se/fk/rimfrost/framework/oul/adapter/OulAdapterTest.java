package se.fk.rimfrost.framework.oul.adapter;

import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.http.Fault;
import io.quarkus.test.InjectMock;
import io.quarkus.test.component.QuarkusComponentTest;
import jakarta.inject.Inject;
import se.fk.rimfrost.framework.oul.exception.OulException;
import se.fk.rimfrost.framework.oul.model.CreateOperativUppgiftRequest;
import se.fk.rimfrost.framework.oul.model.ImmutableCreateOperativUppgiftRequest;
import se.fk.rimfrost.framework.oul.model.ImmutableErbjudande;
import se.fk.rimfrost.framework.oul.model.ImmutableOperativUppgift;
import se.fk.rimfrost.framework.oul.model.ImmutableProcessInfo;
import se.fk.rimfrost.framework.oul.model.OperativUppgift;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;

@QuarkusComponentTest(useSystemConfigSources = true)
public class OulAdapterTest
{

   private static WireMockServer server;

   private static final UUID HANDLAGGNING_ID = UUID.fromString("a1b2c3d4-e5f6-7890-abcd-ef1234567890");
   private static final UUID UPPGIFT_ID = UUID.fromString("b2c3d4e5-f6a7-8901-bcde-f12345678901");

   @Inject
   OulAdapter oulAdapter;

   @InjectMock
   OulMapper oulMapper;

   @BeforeAll
   public static void setup()
   {
      server = new WireMockServer(
            options()
                  .dynamicPort()
                  .usingFilesUnderDirectory("src/test/resources"));
      server.start();

      System.setProperty("oul.api.base-url", server.baseUrl());
   }

   @AfterAll
   public static void teardown()
   {
      server.stop();
   }

   @BeforeEach
   void resetStubs()
   {
      server.resetToDefaultMappings();
   }

   // createOperativUppgift tests

   @Test
   void createUppgiftThrowsBadRequest()
   {
      server.stubFor(WireMock.post(WireMock.urlPathEqualTo("/uppgifter"))
            .willReturn(WireMock.aResponse().withStatus(400)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.createOperativUppgift(createRequest()));
      assertEquals(OulException.ErrorType.BAD_REQUEST, exception.getErrorType());
   }

   @Test
   void createUppgiftThrowsServiceUnavailable()
   {
      server.stubFor(WireMock.post(WireMock.urlPathEqualTo("/uppgifter"))
            .willReturn(WireMock.aResponse().withFault(Fault.CONNECTION_RESET_BY_PEER)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.createOperativUppgift(createRequest()));
      assertEquals(OulException.ErrorType.SERVICE_UNAVAILABLE, exception.getErrorType());
   }

   @Test
   void createUppgiftThrowsUnexpectedError()
   {
      server.stubFor(WireMock.post(WireMock.urlPathEqualTo("/uppgifter"))
            .willReturn(WireMock.aResponse().withStatus(500)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.createOperativUppgift(createRequest()));
      assertEquals(OulException.ErrorType.UNEXPECTED_ERROR, exception.getErrorType());
   }

   @Test
   void createUppgiftReturnsOperativUppgift() throws OulException
   {

      var expected = operativUppgift();
      Mockito.when(oulMapper.toOperativUppgift(any())).thenReturn(expected);

      var result = oulAdapter.createOperativUppgift(createRequest());

      assertNotNull(result);
      assertEquals(expected, result);
   }

   @Test
   void endUppgiftThrowsNotFound()
   {
      server.stubFor(WireMock.post(WireMock.urlPathMatching("/uppgifter/[^/]+/end"))
            .willReturn(WireMock.aResponse().withStatus(404)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.endOperativUppgift(UPPGIFT_ID, "test-reason"));
      assertEquals(OulException.ErrorType.NOT_FOUND, exception.getErrorType());
   }

   @Test
   void endUppgiftThrowsBadRequest()
   {
      server.stubFor(WireMock.post(WireMock.urlPathMatching("/uppgifter/[^/]+/end"))
            .willReturn(WireMock.aResponse().withStatus(400)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.endOperativUppgift(UPPGIFT_ID, "test-reason"));
      assertEquals(OulException.ErrorType.BAD_REQUEST, exception.getErrorType());
   }

   @Test
   void endUppgiftThrowsServiceUnavailable()
   {
      server.stubFor(WireMock.post(WireMock.urlPathMatching("/uppgifter/[^/]+/end"))
            .willReturn(WireMock.aResponse().withFault(Fault.CONNECTION_RESET_BY_PEER)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.endOperativUppgift(UPPGIFT_ID, "test-reason"));
      assertEquals(OulException.ErrorType.SERVICE_UNAVAILABLE, exception.getErrorType());
   }

   @Test
   void endUppgiftThrowsUnexpectedError()
   {
      server.stubFor(WireMock.post(WireMock.urlPathMatching("/uppgifter/[^/]+/end"))
            .willReturn(WireMock.aResponse().withStatus(500)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.endOperativUppgift(UPPGIFT_ID, "test-reason"));
      assertEquals(OulException.ErrorType.UNEXPECTED_ERROR, exception.getErrorType());
   }

   @Test
   void endUppgiftReturnsOperativUppgift() throws OulException
   {

      var expected = operativUppgift();
      Mockito.when(oulMapper.toOperativUppgift(any())).thenReturn(expected);

      var result = oulAdapter.endOperativUppgift(UPPGIFT_ID, "test-reason");

      assertNotNull(result);
      assertEquals(expected, result);
   }

   @Test
   void endUppgiftIgnoresUnknownProperty() throws OulException
   {
      var unknownPropertyId = UUID.fromString("1faabd49-e7ae-4aed-8085-e93fc3d7cf3f");
      var expected = operativUppgift();
      Mockito.when(oulMapper.toOperativUppgift(any())).thenReturn(expected);

      assertDoesNotThrow(() -> oulAdapter.endOperativUppgift(unknownPropertyId, "test-reason"));
   }

   // unassignOperativUppgift tests

   @Test
   void unassignUppgiftThrowsNotFound()
   {
      server.stubFor(WireMock.post(WireMock.urlPathMatching("/uppgifter/[^/]+/unassign"))
            .willReturn(WireMock.aResponse().withStatus(404)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.unassignOperativUppgift(UPPGIFT_ID));
      assertEquals(OulException.ErrorType.NOT_FOUND, exception.getErrorType());
   }

   @Test
   void unassignUppgiftThrowsServiceUnavailable()
   {
      server.stubFor(WireMock.post(WireMock.urlPathMatching("/uppgifter/[^/]+/unassign"))
            .willReturn(WireMock.aResponse().withFault(Fault.CONNECTION_RESET_BY_PEER)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.unassignOperativUppgift(UPPGIFT_ID));
      assertEquals(OulException.ErrorType.SERVICE_UNAVAILABLE, exception.getErrorType());
   }

   @Test
   void unassignUppgiftThrowsUnexpectedError()
   {
      server.stubFor(WireMock.post(WireMock.urlPathMatching("/uppgifter/[^/]+/unassign"))
            .willReturn(WireMock.aResponse().withStatus(500)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.unassignOperativUppgift(UPPGIFT_ID));
      assertEquals(OulException.ErrorType.UNEXPECTED_ERROR, exception.getErrorType());
   }

   @Test
   void unassignUppgiftSucceeds() throws OulException
   {
      server.stubFor(WireMock.post(WireMock.urlPathMatching("/uppgifter/[^/]+/unassign"))
            .willReturn(WireMock.aResponse().withStatus(200)));

      oulAdapter.unassignOperativUppgift(UPPGIFT_ID);
   }

   @Test
   void getUtforareThrowsNotFound()
   {
      server.stubFor(WireMock.get(WireMock.urlPathMatching("/uppgifter/[^/]+/utforare"))
            .willReturn(WireMock.aResponse().withStatus(404)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.getOperativUppgiftUtforare(UPPGIFT_ID));
      assertEquals(OulException.ErrorType.NOT_FOUND, exception.getErrorType());
      assertEquals(0, server.findUnmatchedRequests().getRequests().size());
   }

   @Test
   void getUtforareThrowsServiceUnavailable()
   {
      server.stubFor(WireMock.get(WireMock.urlPathMatching("/uppgifter/[^/]+/utforare"))
            .willReturn(WireMock.aResponse().withFault(Fault.CONNECTION_RESET_BY_PEER)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.getOperativUppgiftUtforare(UPPGIFT_ID));
      assertEquals(OulException.ErrorType.SERVICE_UNAVAILABLE, exception.getErrorType());
   }

   @Test
   void getUtforareThrowsUnexpectedError()
   {
      server.stubFor(WireMock.get(WireMock.urlPathMatching("/uppgifter/[^/]+/utforare"))
            .willReturn(WireMock.aResponse().withStatus(500)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.getOperativUppgiftUtforare(UPPGIFT_ID));
      assertEquals(OulException.ErrorType.UNEXPECTED_ERROR, exception.getErrorType());
   }

   @Test
   void getUtforareThrowsUnexpectedErrorAtNullResponse()
   {
      server.stubFor(WireMock.get(WireMock.urlPathMatching("/uppgifter/[^/]+/utforare"))
            .willReturn(WireMock.aResponse().withHeader("Content-Type", "application/json").withBody((String) null)));

      var exception = assertThrows(OulException.class, () -> oulAdapter.getOperativUppgiftUtforare(UPPGIFT_ID));
      assertEquals(OulException.ErrorType.UNEXPECTED_ERROR, exception.getErrorType());
   }

   @Test
   void getUtforareSucceeds() throws OulException
   {
      server.stubFor(WireMock.get(WireMock.urlPathMatching("/uppgifter/[^/]+/utforare"))
            .willReturn(WireMock.aResponse().withHeader("Content-Type", "application/json")
                  .withBody("{\"utforare\": {\"typId\": \"abcd\", \"varde\": \"1234\"}}")));

      var utforare = oulAdapter.getOperativUppgiftUtforare(UUID.randomUUID());

      assertTrue(utforare.isPresent());
      assertEquals("abcd", utforare.get().typId());
      assertEquals("1234", utforare.get().varde());
   }

   @Test
   void getUtforareSucceedsWithNullUtforare() throws OulException
   {
      server.stubFor(WireMock.get(WireMock.urlPathMatching("/uppgifter/[^/]+/utforare"))
            .willReturn(WireMock.aResponse().withHeader("Content-Type", "application/json").withBody("{\"utforare\": null}")));

      var utforare = oulAdapter.getOperativUppgiftUtforare(UUID.randomUUID());

      assertTrue(utforare.isEmpty());
   }

   // En OUL som fortfarande skickar det gamla fältnamnet typ_id (före oul-management-openapi 2.0.0)
   // ger ett OulException, inte ett NullPointerException: typId är obligatoriskt och svaret går inte
   // att deserialisera.
   @Test
   void getUtforareFails_whenOulSendsOldFieldName()
   {
      server.stubFor(WireMock.get(WireMock.urlPathMatching("/uppgifter/[^/]+/utforare"))
            .willReturn(WireMock.aResponse().withHeader("Content-Type", "application/json")
                  .withBody("{\"utforare\": {\"typ_id\": \"abcd\", \"varde\": \"1234\"}}")));

      assertThrows(OulException.class, () -> oulAdapter.getOperativUppgiftUtforare(UUID.randomUUID()));
   }

   // helpers

   private static CreateOperativUppgiftRequest createRequest()
   {
      var processInfo = ImmutableProcessInfo.builder()
            .cloudeventAttributes(Map.of("source", "test-source", "type", "test-type"))
            .build();

      return ImmutableCreateOperativUppgiftRequest.builder()
            .version("1.0")
            .handlaggningId(HANDLAGGNING_ID)
            .regel("TEST_REGEL")
            .beskrivning("Testbeskrivning")
            .verksamhetslogik("TEST_VERKSAMHETSLOGIK")
            .roll("HANDLAGGARE")
            .url("test.com/uppgifter")
            .subTopic("test-subtopic")
            .erbjudande(ImmutableErbjudande.builder().id("959b609d-7402-4ef4-ad74-8c6082c9846a").namn("VAH").build())
            .processInfo(processInfo)
            .assignable(true)
            .build();
   }

   private static OperativUppgift operativUppgift()
   {
      var processInfo = ImmutableProcessInfo.builder()
            .cloudeventAttributes(Map.of("source", "test-source"))
            .build();

      return ImmutableOperativUppgift.builder()
            .uppgiftId(UPPGIFT_ID)
            .handlaggningId(HANDLAGGNING_ID)
            .status("ACTIVE")
            .processInfo(processInfo)
            .build();
   }
}
