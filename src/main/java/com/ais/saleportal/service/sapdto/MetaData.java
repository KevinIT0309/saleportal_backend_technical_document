package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MetaData {

    @JsonProperty("id")
    private String id;
    @JsonProperty("uri")
    private String uri;
    @JsonProperty("type")
    private String type;

    public MetaData(){
    }

    public MetaData(String id, String uri, String type){
        this.id = id;
        this.uri = uri;
        this.type = type;
    }

    // =-=-=-= Getter =-=-=-= //
    public String getId(){
        return id;
    }
    public String getUri(){
        return uri;
    }
    public String getType(){
        return type;
    }
    // =-=-=-= Setter =-=-=-= //
    @JsonProperty("id")
    public void setId(String id){
        this.id = id;
    }
    @JsonProperty("uri")
    public void setUri(String uri){
        this.uri = uri;
    }
    @JsonProperty("type")
    public void setType(String type){
        this.type = type;
    }

}
