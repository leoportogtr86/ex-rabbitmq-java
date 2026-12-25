package com.porto;

import com.rabbitmq.client.ConnectionFactory;

public class SecuritySmoke {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("127.0.0.1");
        factory.useSslProtocol();
        if (!factory.isSSL()) throw new AssertionError("TLS não habilitado");
        if (!"127.0.0.1".equals(factory.getHost())) throw new AssertionError("host incorreto");
        // Não cria conexão e não acessa broker.
    }
}
