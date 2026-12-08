/*
 * Copyright 2002-2024 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.remoting.httpinvoker;

import java.net.HttpURLConnection;
import java.util.Locale;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

/**
 * Unit tests for {@link SimpleHttpInvokerRequestExecutor}.
 */
@SuppressWarnings("deprecation")
class SimpleHttpInvokerRequestExecutorTests {

	@Test  // CVE-2024-38820
	void isGzipResponseWithTurkishDefaultLocale() {
		Locale defaultLocale = Locale.getDefault();
		try {
			Locale.setDefault(new Locale("tr", "TR"));
			SimpleHttpInvokerRequestExecutor executor = new SimpleHttpInvokerRequestExecutor();

			HttpURLConnection con = mock(HttpURLConnection.class);
			given(con.getHeaderField("Content-Encoding")).willReturn("GZIP");
			assertThat(executor.isGzipResponse(con)).isTrue();

			HttpURLConnection plainCon = mock(HttpURLConnection.class);
			given(plainCon.getHeaderField("Content-Encoding")).willReturn("IDENTITY");
			assertThat(executor.isGzipResponse(plainCon)).isFalse();
		}
		finally {
			Locale.setDefault(defaultLocale);
		}
	}

}
