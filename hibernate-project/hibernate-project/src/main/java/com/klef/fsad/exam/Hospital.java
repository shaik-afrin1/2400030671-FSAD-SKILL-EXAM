package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="hospital")
public class Hospital 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String name;
	private String description;
	private String date;
	private String status;
	public Hospital() {}
		public Hospital(String name,String description,String date,String status)
		{
			this. name = name;
			this.description =description;
			this. date=date;
			this.status=status;
		}
		public int getId()
		{
			return id;
		}
		public void setName(String name)
		{
			this.name=name;
		}
		public String getName()
		{
			return name;
		}
		public void setDescription(String description)
		{
			this.description=description;
		}
		public String getDescription()
		{
			return description;
		}
		public void setDate(String date)
		{
			this.date=date;
		}
		public String getDate()
		{
			return date;
		}
		public void setStatus(String status)
		{
			this.status=status;
		}
		public String getStatus()
		{
			return status;
		}
}
