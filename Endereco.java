/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package CadastroCEP;

import com.google.gson.annotations.SerializedName;
/**
 *
 * @author Aluno
 */
public record Endereco (String cep,

@SerializedName ("state") // Traduz 'state' do JSON para 'uf'
String uf,

@SerializedName ("city")// Traduz 'city' do JSON para 'cidade'
String cidade,

@SerializedName ("neighborhood")// Traduz 'neighborhood' do JSON para 'bairro'
String bairro,

@SerializedName ("street")// Traduz 'street' do JSON para 'logradouro'
String logradouro,

String service // Opcional: indica qual servico retornou o CEP

) {
    
}
